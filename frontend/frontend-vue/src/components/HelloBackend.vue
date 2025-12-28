<template>
<h1 class="h1" align="center"> FileFluent </h1>
  <v-container class="card-container">
    <v-row align="center" justify="center">
      <v-col cols="12" sm="6" class="text-center">
        <h3> Upload your document here:</h3>
        

        <v-file-input
          label="Choose file"
          v-model="selectedFile"
        />

        <p v-if="selectedFile">
          File: {{selectedFile.name}}
        </p>


        <v-btn
          variant="elevated"
          @click="selectedFile && showMessage()"
          class="upload-btn"
        >
          Upload
        </v-btn>
        <p class="upload-message">{{ message }}</p>

      </v-col>
    </v-row>
  </v-container>
</template>


<script setup>
import axios from "axios"
import { ref, onMounted  } from "vue"

const message = ref("")
const selectedFile = ref(null)

async function showMessage(){
  if (!selectedFile.value) return;

  const formData = new FormData();
  formData.append("file", selectedFile.value);

  try {
    const res = await axios.post(
      "http://localhost:8080/api/upload",
      formData,
      {
        headers: {
          "Content-Type": "multipart/form-data"
        }
      }
    )

    message.value = res.data // "File uploaded successfully"
  } catch (error) {
    console.error(error)
    message.value = "Upload failed"
  }
}
  
</script>







<style scoped>
.card-container {
  background-color: #c2e1e2ff;
  padding: 30px;
  border-radius: 12px;
  box-shadow: 0px 6px 15px rgba(0,0,0,0.1);
}

h1 {
  color: #240588ff;
  font-weight: 700;
  margin-bottom: 10px;
}

h3 {
  font-weight: 500; 
  margin-bottom: 20px;
  color: #240588ff;
}

.file-input {
  
  margin-bottom: 20px;
}

.upload-btn {
  background-color: #240588ff;
  color: #ffff;
  transition: all 0.2s ease;
}

.upload-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0px 6px 12px rgba(0,0,0,0.2);
}


.upload-message {
  color: black;
  font-weight: 500;
  margin-top: 15px;
}

.selected-file {
  font-size: 14px;
  color: #333;
  margin-top: 10px;
}
</style>

