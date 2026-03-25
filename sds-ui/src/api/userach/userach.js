import request from '@/utils/request'

// 查询用户成就记录列表
export function listUserach(query) {
  return request({
    url: '/userach/userach/list',
    method: 'get',
    params: query
  })
}

// 查询用户成就记录详细
export function getUserach(id) {
  return request({
    url: '/userach/userach/' + id,
    method: 'get'
  })
}

// 新增用户成就记录
export function addUserach(data) {
  return request({
    url: '/userach/userach',
    method: 'post',
    data: data
  })
}

// 修改用户成就记录
export function updateUserach(data) {
  return request({
    url: '/userach/userach',
    method: 'put',
    data: data
  })
}

// 删除用户成就记录
export function delUserach(id) {
  return request({
    url: '/userach/userach/' + id,
    method: 'delete'
  })
}
