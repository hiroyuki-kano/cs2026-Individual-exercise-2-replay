<script lang="ts">
    import { getContext, onMount } from "svelte";
    import { goto } from "$app/navigation";
    import type { User } from "$lib/types/UserType";

    const auth: {
        loginUser: User;
        setLoginStatus: (user: User) => void;
        setLogout: () => void;
    } = getContext("auth");

    const { children } = $props();

    onMount(() => {
        if (!auth.loginUser.username) {
            goto("/login");
        }
    });
</script>

{#if auth.loginUser.username}
    {@render children()}
{/if}
