<script setup lang="ts">
import {healthCheck} from "@/api/healthCheck.ts";
import BasicLayout from "@/layouts/BasicLayout.vue";


healthCheck().then((res) => {
  console.log(res)
})
</script>

<template>
  <BasicLayout />
</template>

<style></style>
