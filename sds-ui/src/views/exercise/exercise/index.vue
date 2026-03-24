<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="openId" prop="openId">
        <el-input
          v-model="queryParams.openId"
          placeholder="请输入openId"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运动类型" prop="sportType">
        <el-input
          v-model="queryParams.sportType"
          placeholder="请输入运动类型"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运动时长" prop="duration">
        <el-input
          v-model="queryParams.duration"
          placeholder="请输入运动时长"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="消耗热量" prop="calories">
        <el-input
          v-model="queryParams.calories"
          placeholder="请输入消耗热量"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="代谢当量" prop="metValue">
        <el-input
          v-model="queryParams.metValue"
          placeholder="请输入代谢当量"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="体重" prop="weight">
        <el-input
          v-model="queryParams.weight"
          placeholder="请输入体重"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运动日期" prop="date">
        <el-date-picker clearable
          v-model="queryParams.date"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择运动日期">
        </el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['exercise:exercise:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['exercise:exercise:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['exercise:exercise:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['exercise:exercise:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="exerciseList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="openId" align="center" prop="openId" />
      <el-table-column label="运动类型" align="center" prop="sportType" />
      <el-table-column label="运动时长（分钟）" align="center" prop="duration" />
      <el-table-column label="消耗热量（卡路里）" align="center" prop="calories" />
      <el-table-column label="代谢当量（MET）" align="center" prop="metValue" />
      <el-table-column label="体重（千克）" align="center" prop="weight" />
      <el-table-column label="运动日期" align="center" prop="date" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.date, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createdTime" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createdTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="运动感受" align="center" prop="feeling" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['exercise:exercise:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['exercise:exercise:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改运动记录对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="exerciseRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="openId" prop="openId">
          <el-input v-model="form.openId" placeholder="请输入openId" />
        </el-form-item>
        <el-form-item label="运动类型" prop="sportType">
          <el-input v-model="form.sportType" placeholder="请输入运动类型" />
        </el-form-item>
        <el-form-item label="运动时长" prop="duration">
          <el-input v-model="form.duration" placeholder="请输入运动时长（分钟）" />
        </el-form-item>
        <el-form-item label="消耗热量" prop="calories">
          <el-input v-model="form.calories" placeholder="请输入消耗热量（卡路里）" />
        </el-form-item>
        <el-form-item label="代谢当量" prop="metValue">
          <el-input v-model="form.metValue" placeholder="请输入代谢当量（MET）" />
        </el-form-item>
        <el-form-item label="体重" prop="weight">
          <el-input v-model="form.weight" placeholder="请输入体重（千克）" />
        </el-form-item>
        <el-form-item label="运动日期" prop="date">
          <el-date-picker clearable
            v-model="form.date"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择运动日期">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="创建时间" prop="createdTime">
          <el-date-picker clearable
            v-model="form.createdTime"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择创建时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="运动感受" prop="feeling">
          <el-input v-model="form.feeling" placeholder="请输入运动感受" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Exercise">
import { listExercise, getExercise, delExercise, addExercise, updateExercise } from "@/api/exercise/exercise"

const { proxy } = getCurrentInstance()

const exerciseList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    openId: null,
    sportType: null,
    duration: null,
    calories: null,
    metValue: null,
    weight: null,
    date: null,
  },
  rules: {
    openId: [
      { required: true, message: "openId不能为空", trigger: "blur" }
    ],
    sportType: [
      { required: true, message: "运动类型不能为空", trigger: "blur" }
    ],
    duration: [
      { required: true, message: "运动时长不能为空", trigger: "blur" }
    ],
    calories: [
      { required: true, message: "消耗热量不能为空", trigger: "blur" }
    ],
    metValue: [
      { required: true, message: "代谢当量不能为空", trigger: "blur" }
    ],
    weight: [
      { required: true, message: "体重不能为空", trigger: "blur" }
    ],
    date: [
      { required: true, message: "运动日期不能为空", trigger: "blur" }
    ],
    createdTime: [
      { required: true, message: "创建时间不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询运动记录列表 */
function getList() {
  loading.value = true
  listExercise(queryParams.value).then(response => {
    exerciseList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    openId: null,
    sportType: null,
    duration: null,
    calories: null,
    metValue: null,
    weight: null,
    date: null,
    createdTime: null,
    feeling: null
  }
  proxy.resetForm("exerciseRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加运动记录"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getExercise(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改运动记录"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["exerciseRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateExercise(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addExercise(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除运动记录编号为"' + _ids + '"的数据项？').then(function() {
    return delExercise(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('exercise/exercise/export', {
    ...queryParams.value
  }, `exercise_${new Date().getTime()}.xlsx`)
}

getList()
</script>
