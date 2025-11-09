<template>
  <div class="main-content">
    <div class="table" style="width: 80%; margin: 20px auto">
      <el-table :data="historyData" stripe>
        <el-table-column prop="orderId" label="Order ID" show-overflow-tooltip></el-table-column>
        <el-table-column prop="userName" label="Username" show-overflow-tooltip></el-table-column>
        <el-table-column prop="spaceName" label="Area"></el-table-column>
        <el-table-column prop="typeName" label="Seat"></el-table-column>
        <el-table-column prop="seatName" label="Seat Num"></el-table-column>
        <el-table-column prop="inTime" label="Start Time"></el-table-column>
        <el-table-column prop="outTime" label="Leave Time" width="100"></el-table-column>


      </el-table>

      <div class="pagination" style="margin-top: 20px">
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

  </div>
</template>

<script>

export default {

  data() {
    return {
      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
      historyData: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
    }
  },
  mounted() {
    this.loadHistory(1)
  },
  // methods：本页面所有的点击事件或者其他函数定义区
  methods: {
    loadHistory(pageNum){
      if (pageNum) this.pageNum = pageNum
      this.$request.get('/checkin/selectPage', {
        params: {
          pageNum: this.pageNum,
          pageSize: this.pageSize,
          userId: this.user.id,
        }
      }).then(res => {
        if (res.code === '200') {
          this.historyData = res.data?.list
          this.total = res.data?.total
        }else{
          this.$message.error(res.msg)
        }
      })

    },
    handleCurrentChange(pageNum) {
      this.loadOrders(pageNum)
    },




  }
}
</script>

