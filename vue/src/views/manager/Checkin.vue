<template>
  <div>
    <div class="search">
      <el-input placeholder="Please enter the key query" style="width: 200px" v-model="orderId"></el-input>
      <el-button type="info" plain style="margin-left: 10px" @click="load(1)">Query</el-button>
      <el-button type="warning" plain style="margin-left: 10px" @click="reset">Reset</el-button>
    </div>

    <div class="operation">
      <el-button type="primary" plain @click="handleAdd">Checkin seating</el-button>
      <el-button type="danger" plain @click="delBatch">Delete batch</el-button>
    </div>

    <div class="table">
      <el-table :data="tableData" stripe  @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" align="center"></el-table-column>
        <el-table-column prop="orderId" label="Order ID" show-overflow-tooltip></el-table-column>
        <el-table-column prop="userName" label="Username" show-overflow-tooltip></el-table-column>
        <el-table-column prop="spaceName" label="Area"></el-table-column>
        <el-table-column prop="typeName" label="Seat"></el-table-column>
        <el-table-column prop="seatName" label="Seat Num"></el-table-column>
        <el-table-column prop="inTime" label="Start Time"></el-table-column>
        <el-table-column prop="outTime" label="Leave Time" width="100"></el-table-column>

        <el-table-column label="Operation" width="180" align="center">
          <template v-slot="scope">
            <el-button plain type="primary" size="mini" @click=exit(scope.row.id) :disabled="scope.row.outTime">Checkout</el-button>
            <el-button plain type="danger" size="mini" @click=del(scope.row.id)>Delete</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
            background
            @current-change="handleCurrentChange"
            :current-page="pageNum"
            :page-sizes="[5, 10, 20]"
            :page-size="pageSize"
            layout="total, prev, pager, next"
            :total="total">
        </el-pagination>
      </div>
    </div>
  <el-dialog title="Please fill in the information" :visible.sync="fromVisible" width="40%" :close-on-click-modal="false" destroy-on-close>
    <el-form :model="form" label-width="200px" style="padding-right: 50px ;">
      <el-form-item label="Choose Order" prop="orderId">
        <el-select v-model="form.orderId" placeholder="Please select an order" style="width: 100%" @change="loadSeatData(form.orderId)">
          <el-option v-for="item in ordersData" :label="item.orderId + ' - ' + item.userName + ' - ' + item.typeName" :value="item.orderId" :key="item.id"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="Seat Assignment" prop="orderId" >
        <el-select v-model="form.seatId" placeholder="Please Choose Seat Id" style="width: 100%">
          <el-option v-for="item in seatData" :label="item.name" :value="item.id" :key="item.id"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item prop="inTime" label="In time">
        <el-date-picker v-model="form.inTime" type="datetime" placeholder="Choose date" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
      </el-form-item>
    </el-form>

    <div slot="footer" class="dialog-footer">
      <el-button @click="fromVisible = false">cancel</el-button>
      <el-button type="primary" @click="save">save</el-button>
    </div>
  </el-dialog>


  </div>
</template>

<script>
export default {
  name: "Seat",
  data() {
    return {
      tableData: [],  // 所有的数据
      pageNum: 1,   // 当前的页码
      pageSize: 10,  // 每页显示的个数
      total: 0,
      orderId: null,
      fromVisible: false,
      form: {},
      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
      typeData: [],
      spaceData: [],
      ids: [],
      ordersData: [],
      seatData: [],
    }
  },
  created() {
    this.load(1)
    this.loadOrders()

  },
  methods: {
    loadOrders() {
      this.$request.get('/orders/selectChecking').then(res => {
        if (res.code === '200') {
          this.ordersData = res.data
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    loadSeatData(orderId) {
      this.$request.get('/seat/selectByTypeId?orderId=' + orderId).then(res => {
        if (res.code === '200') {
          this.seatData = res.data
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    loadSpaces(){
      //查询位置类型
      this.$request.get('/space/selectAll').then(res =>{
        if(res.code === '200'){
          this.spaceData = res.data
        }else{
          this.$message.error(res.msg)
        }

      })
    },
    handleAdd() {   // 新增数据
      this.form = {}  // 新增数据的时候清空数据
      this.fromVisible = true   // 打开弹窗
    },
    handleEdit(row) {   // 编辑数据
      this.form = JSON.parse(JSON.stringify(row))  // 给form对象赋值  注意要深拷贝数据
      this.fromVisible = true   // 打开弹窗
    },
    save() {   // 保存按钮触发的逻辑  它会触发新增或者更新
      this.$request({
        url: this.form.id ? '/checkin/update' : '/checkin/add',
        method: this.form.id ? 'PUT' : 'POST',
        data: this.form
      }).then(res => {
        if (res.code === '200') {  // 表示成功保存
          this.$message.success('Save Successfully')
          this.load(1)
          this.fromVisible = false
        } else {
          this.$message.error(res.msg)  // 弹出错误的信息
        }
      })
    },
    del(id) {   // 单个删除
      this.$confirm('Are you sure to delete?', 'Confirm Delete', {type: "warning"}).then(response => {
        this.$request.delete('/checkin/delete/' + id).then(res => {
          if (res.code === '200') {   // 表示操作成功
            this.$message.success('Operate Successfully')
            this.load(1)
          } else {
            this.$message.error(res.msg)  // 弹出错误的信息
          }
        })
      }).catch(() => {
      })
    },
    exit(id) {
      this.$request.get('/checkin/exit/' + id).then(res => {
        if (res.code === '200') {
          this.$message.success('Check-out Successfully')
          this.load(1)
        } else {
          this.$message.error(res.msg)
        }
      })
    },
    handleSelectionChange(rows) {   // 当前选中的所有的行数据
      this.ids = rows.map(v => v.id)   //  [1,2]
    },
    delBatch() {   // 批量删除
      if (!this.ids.length) {
        this.$message.warning('Please select data')
        return
      }
      this.$confirm('Are you sure to delete this data in bulk？', 'Confirm Delete', {type: "warning"}).then(response => {
        this.$request.delete('/checkin/delete/batch', {data: this.ids}).then(res => {
          if (res.code === '200') {   // 表示操作成功
            this.$message.success('Operate Successfully')
            this.load(1)
          } else {
            this.$message.error(res.msg)  // 弹出错误的信息
          }
        })
      }).catch(() => {
      })
    },
    load(pageNum) {  // 分页查询
      if (pageNum) this.pageNum = pageNum
      this.$request.get('/checkin/selectPage', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          orderId: this.orderId,
        }
      }).then(res => {
        if (res.code === '200') {
          this.tableData = res.data?.list
          this.total = res.data?.total
        }else{
          this.$message.error(res.msg)
        }
      })
    },
    reset() {
      this.orderId = null
      this.load(1)
    },
    handleCurrentChange(pageNum) {
      this.load(pageNum)
    },
  }
}
</script>

<style scoped>

</style>
