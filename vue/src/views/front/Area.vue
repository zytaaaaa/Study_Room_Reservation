<template>
  <div class="main-content">
    <div style="width: 60%; margin: 20px auto; display: flex">
      <div style="flex: 1;">
        <img :src="spaceData.avatar" alt="" style="width: 100%; height: 250px; border-radius: 10px">
      </div>
      <div style="flex: 1; margin-left: 30px">
        <div style="font-size: 18px; font-weight: bold; color: #0F294DFF">{{spaceData.name}}</div>
        <div style="color: #0F294DFF; margin-top: 10px; overflow: hidden; text-overflow: ellipsis; display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 5">Area Description: {{spaceData.description}}</div>

      </div>
      <div style="flex: 1"></div>
    </div>
    <div style="width: 60%; margin: 0 auto">
      <el-row :gutter="20">
        <el-col :span="6" v-for="item in typeData">
          <img :src="item.img" style="width: 100%; height: 200px; border-radius: 10px" alt="" @click="navToDetail(item)">
          <div style="font-size: 16px; margin-top: 10px; color: #455873FF">
            <span style="font-weight: bold;">{{item.name}}</span>
            <span style="font-weight: bold; font-size: 16px; color: red; margin-left: 10px">￥{{item.price}}</span>
            <span style="font-size: 14px; color: #455873FF; margin-left: 20px"><i class="el-icon-s-management"></i> Remain {{item.num}} </span>
          </div>
        </el-col>
      </el-row>
    </div>


  </div>
</template>

<script>

export default {

  data() {
    let spaceId = this.$route.query.id
    return {
      spaceData: [],
      typeData: [],
      spaceId: spaceId,

    }
  },
  mounted() {
    this.loadSpaces()
    this.loadTypes()

  },
  // methods：本页面所有的点击事件或者其他函数定义区
  methods: {
    loadSpaces(){
      this.$request.get('/space/selectById?id=' + this.spaceId).then(res => {
        if(res.code === '200'){
          this.spaceData = res.data
        }else{
          this.$message.error(res.msg)
        }
      })
     // console.log(this.spaceId)
    },
    loadTypes(){
      this.$request.get('/type/selectBySpaceId?id=' + this.spaceId).then(res => {
        if(res.code === '200'){
          this.typeData = res.data
        }else{
          this.$message.error(res.msg)
        }
      })
    },
    navToDetail(item){
      if(item.num ===0){
        this.$message.warning('the area do not have empty seat')
        return
      }
      location.href = '/front/detail?id=' + item.id
    }

  }
}
</script>
