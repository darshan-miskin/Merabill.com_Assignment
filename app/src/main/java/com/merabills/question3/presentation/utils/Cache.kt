package com.merabills.question3.presentation.utils

import java.util.Stack

abstract class Cache<T> {
    private val stack = Stack<T>()
    fun size() = stack.size
    protected abstract fun createInstance(): T

    fun createCache(){
        val instance = createInstance()
        stack.push(instance)
    }
    fun acquireCache(): T {
        return if(stack.isNotEmpty()) stack.pop() else createInstance()
    }
}