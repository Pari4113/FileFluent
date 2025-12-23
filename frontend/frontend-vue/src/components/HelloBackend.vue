<template>
  <v-container class="fill-height">
    <v-row align="center" justify="center">
      <v-col cols="12" sm="6" class="text-center">
        <p>{{ message }}</p>

        <v-file-input
          label="Choose file"
          v-model="selectedFile"
        />

        <p v-if="selectedFile">
          File: {{selectedFile.name}}
        </p>


        <v-btn
          color="primary"
          variant="elevated"
          :disabled="!selectedFile"
          @click="showMessage"
        >
          Upload
        </v-btn>
      </v-col>
    </v-row>
  </v-container>
</template>


<script setup>
import axios from "axios"
import { ref, onMounted  } from "vue"

const message = ref("")
const selectedFile = ref(null)


onMounted(async () => {
  const res = await axios.get("http://localhost:8080/api/hello")
  message.value = res.data
})



function showMessage() {
  console.log(selectedFile.value)
}
</script>
