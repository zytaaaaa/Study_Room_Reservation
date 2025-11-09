<template>
  <div class="main-content">
    <div style="width: 75%; margin: 10px auto;">
      <div style="font-weight: 700; font-size: 16px; padding: 15px 30px; border-bottom: 1px solid #eeeeee">Detail Information</div>
      <div style="display: flex; margin-top: 20px; padding: 0 60px">
        <div style="flex: 3; ">
          <img :src="typeData.img" alt="" style="width: 100%; height: 500px; border-radius: 10px">
        </div>
        <div style="flex: 2">
          <div style="font-size: 16px; font-weight: bold; margin: 0 15px">Basic Information</div>
          <div style="font-size: 14px; margin: 15px 20px; display: flex; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">
            <span style="flex: 2">
              <i class="el-icon-circle-check"></i>Type：{{typeData.name}}
            </span>
            <span style="flex: 1">
              <i class="el-icon-circle-check"></i>Retain：{{typeData.num}}
            </span>
            <span style="flex: 1">
              <i class="el-icon-circle-check"></i>Area：{{typeData.spaceName}}
            </span>
          </div>
          <div style="font-size: 16px; font-weight: bold; margin: 10px 15px">We provide</div>
          <div style="font-size: 14px; margin: 15px 15px;">
            <div style="display: flex; white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">
            <span style="flex: 1">
              <i class="el-icon-circle-check"></i> stationery
            </span>
              <span style="flex: 1">
              <i class="el-icon-circle-check"></i> Printer
            </span>
              <span style="flex: 1">
              <i class="el-icon-circle-check"></i> Snacks
            </span>
              <span style="flex: 1">
              <i class="el-icon-circle-check"></i> Plug
            </span>
            </div>

        </div>
          <div style="margin-left: 15px; margin-top: 25px; color: red; font-size: 16px">Price：￥ {{typeData.price}} / h</div>

          <div style="margin-left: 15px; margin-top: 25px">
<!--            <el-button type="warning">Collection</el-button>-->
            <el-button type="success" @click="initDialog">Book Now</el-button>
          </div>

      </div>
      </div>

    </div>
    <div>
      <el-dialog title="Please choose time" :visible.sync="fromVisible" width="30%" :close-on-click-modal="false" destroy-on-close>
        <el-form label-width="100px" style="padding-right: 50px" >
          <el-form-item prop="inTime" label="Start time">
            <el-date-picker
                v-model="inTime"
                type="datetime"
                placeholder="Select date time"
                value-format="yyyy-MM-dd HH:mm:ss"
            >
            </el-date-picker>
          </el-form-item>
          <el-form-item prop="outTime" label="Leave time">
            <el-date-picker
                v-model="outTime"
                type="datetime"
                placeholder="Select date time"
                value-format="yyyy-MM-dd HH:mm:ss"
            >
            </el-date-picker>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="fromVisible = false">Cancel</el-button>
          <el-button type="primary" @click="save">Save</el-button>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>

export default {

  data() {
    let typeId = this.$route.query.id
    return {
      user: JSON.parse(localStorage.getItem('xm-user') || '{}'),
      typeData: [],
      typeId: typeId,
      form: {},
      inTime: null,
      outTime: null,
      fromVisible: false

    }
  },
  mounted() {
    this.loadType()

  },
  // methods：本页面所有的点击事件或者其他函数定义区
  methods: {
    loadType(){
      this.$request.get('/type/selectById?id=' + this.typeId).then(res => {
        if(res.code === '200'){
          this.typeData = res.data
        }else{
          this.$message.error(res.msg)
        }
      })
    },
    initDialog(){
      this.fromVisible = true
    },
    save(){
      let data = {
        userId: this.user.id,
        typeId: this.typeId,
        spaceId: this.typeData.spaceId,
        inTime: this.inTime,
        outTime: this.outTime
      }
      this.$request.post('/orders/add', data).then(res => {
        if (res.code === '200') {  // 表示成功保存
          this.$message.success('Booking successfully')
        } else {
          this.$message.error(res.msg)
        }
      })

    }

  }
}
</script>
