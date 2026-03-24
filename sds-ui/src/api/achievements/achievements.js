import request from '@/utils/request'

// 查询成就信息列表
export function listAchievements(query) {
  return request({
    url: '/achievements/achievements/list',
    method: 'get',
    params: query
  })
}

// 查询成就信息详细
export function getAchievements(id) {
  return request({
    url: '/achievements/achievements/' + id,
    method: 'get'
  })
}

// 新增成就信息
export function addAchievements(data) {
  return request({
    url: '/achievements/achievements',
    method: 'post',
    data: data
  })
}

// 修改成就信息
export function updateAchievements(data) {
  return request({
    url: '/achievements/achievements',
    method: 'put',
    data: data
  })
}

// 删除成就信息
export function delAchievements(id) {
  return request({
    url: '/achievements/achievements/' + id,
    method: 'delete'
  })
}
