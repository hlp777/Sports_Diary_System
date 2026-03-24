import request from '@/utils/request'

// 查询运动记录列表
export function listExercise(query) {
  return request({
    url: '/exercise/exercise/list',
    method: 'get',
    params: query
  })
}

// 查询运动记录详细
export function getExercise(id) {
  return request({
    url: '/exercise/exercise/' + id,
    method: 'get'
  })
}

// 新增运动记录
export function addExercise(data) {
  return request({
    url: '/exercise/exercise',
    method: 'post',
    data: data
  })
}

// 修改运动记录
export function updateExercise(data) {
  return request({
    url: '/exercise/exercise',
    method: 'put',
    data: data
  })
}

// 删除运动记录
export function delExercise(id) {
  return request({
    url: '/exercise/exercise/' + id,
    method: 'delete'
  })
}
