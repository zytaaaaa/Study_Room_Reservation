<template>
  <div class="main-content">
    <div style="position: absolute; font-size: 40px; font-weight: bold; color: green; font-style: italic; top: 250px; left: 200px" >Forest Study Room.</div>
    <div>
      <img src="@/assets/imgs/1.jpg" style="width: 100%; height: 300px; border-bottom-left-radius: 40%; border-bottom-right-radius: 40%" alt="">
    </div>
    <div style="width: 60%; margin: 30px auto; text-align: center">
      <div style="text-align: center; font-size: 25px; font-weight: bold">Upgrade Service</div>
      <div style="display: flex; margin-top: 30px">
        <div style="flex: 1">
          <img src="@/assets/imgs/icon-1.png" style="width: 50px; height: 50px" alt="">
          <div style="font-size: 14px; margin-top: 10px; color: #455873FF">very very good</div>
        </div>
        <div style="flex: 1">
          <img src="@/assets/imgs/icon-2.png" style="width: 50px; height: 50px" alt="">
          <div style="font-size: 14px; margin-top: 10px; color: #455873FF">very very good</div>
        </div>
        <div style="flex: 1">
          <img src="@/assets/imgs/icon-3.png" style="width: 50px; height: 50px" alt="">
          <div style="font-size: 14px; margin-top: 10px; color: #455873FF">very very good</div>
        </div>
      </div>
    </div>
    <div style="width: 60%; margin: 50px auto; text-align: left">
      <div style="text-align: center; font-size: 25px; font-weight: bold">Self-service Reservation</div>

    <div style="margin-top: 30px">
      <el-row :gutter="20">
        <el-col :span="6" v-for="item in spaceData">
          <img :src="item.avatar" style="width: 100%; height: 150px; border-radius: 10px" alt="" @click="navToDetail(item.id)">
          <div style="font-size: 16px; font-weight: bold; margin-top: 10px; color: #455873FF">{{item.name}}</div>
          <div style="margin-top: 10px">
            <span style="font-weight: bold; font-size: 16px; color: #2678f3">{{item.description}}</span>
            <!--<span style="font-size: 14px; color: #455873FF; margin-left: 20px"><i class="el-icon-chat-line-square"></i> 1688 comment</span>-->
          </div>

        </el-col>


      </el-row>

    </div>
    </div>


  </div>
</template>

<script>

export default {

  data() {
    return {
      spaceData: [],

    }
  },
  mounted() {
    this.loadSpaces()

  },
  // methods：本页面所有的点击事件或者其他函数定义区
  methods: {
    loadSpaces(){
      this.$request.get('/space/selectAll').then(res => {
        if(res.code === '200'){
          this.spaceData = res.data
        }else{
          this.$message.error(res.msg)
        }
      })
    },
    navToDetail(id){
      location.href = '/front/area?id='+id
    }

  }
}
</script>
