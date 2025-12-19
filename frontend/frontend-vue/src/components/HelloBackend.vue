<template>
  <div>
    <p>{{ message }}</p>
  </div>
</template>

<script setup>
import axios from "axios"
import { ref, onMounted  } from "vue"

const message = ref("")

onMounted(async () => {
  const res = await axios.get("http://localhost:8080/api/hello")
  message.value = res.data
})
</script>
