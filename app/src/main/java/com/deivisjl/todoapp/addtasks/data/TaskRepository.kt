package com.deivisjl.todoapp.addtasks.data

import com.deivisjl.todoapp.addtasks.ui.model.TaskModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(private val taskDao: TaskDao){

    val tasks: Flow<List<TaskModel>> = taskDao.getTask().map { items -> items.map{
        TaskModel(it.id, it.task, it.selected)
    } }

    suspend fun add(taskModel: TaskModel){
        taskDao.addTask(TaskEntity(taskModel.id, taskModel.task, taskModel.selected))
    }

    suspend fun update(taskModel: TaskModel){
        taskDao.updateTask(TaskEntity(taskModel.id, taskModel.task, taskModel.selected))
    }

    suspend fun  delete(taskModel: TaskModel){
        taskDao.deleteTask(TaskEntity(taskModel.id, taskModel.task, taskModel.selected))
    }
}

//Funcion de extension
fun TaskModel.toData(): TaskEntity{
    return TaskEntity(this.id, this.task, this.selected)
}