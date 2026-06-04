<script lang="ts">
    import { enhance } from "$app/forms";
    import { goto } from "$app/navigation";
    import type { SubmitFunction } from "@sveltejs/kit";
    import { getContext } from "svelte";
    import type { User } from "$lib/types/UserType";

    const auth: {
        loginUser: User;
        setLoginStatus: (user: User) => void;
        setLogout: () => void;
    } = getContext("auth");

    const customEnhance: SubmitFunction = () => {
        return ({ result, update }) => {
            if (result.type === "success") {
                auth.setLoginStatus(result.data as User);
                goto("/todos");
                return;
            } else if (result.type === "failure") {
                alert(result.data?.message ?? "ログインに失敗しました");
            }
            update();
        };
    };
</script>

<div class="login-page">
    <div class="login-form">
        <h2>ログイン</h2>
        <form method="post" use:enhance={customEnhance}>
            <div>
                <label for="username">ユーザー名：</label>
                <input type="text" id="username" name="username" required />
            </div>
            <div>
                <label for="password">パスワード：</label>
                <input type="password" id="password" name="password" required />
            </div>
            <button class="btn-login" type="submit">ログイン</button>
        </form>
    </div>
</div>

<style>
    /* ログイン画面のスタイル */
    .login-page {
        max-width: 800px;
        margin: 0 auto;
        padding: 2rem;
    }

    /* 入力フォームのスタイル */
    .login-form {
        max-width: 400px;
        margin: 2rem auto;
        padding: 2rem;
        border: 1px solid #ccc;
        border-radius: 8px;
    }

    form > div {
        margin: 1rem 0;
    }

    label {
        display: block;
        margin-bottom: 0.5rem;
    }

    input {
        width: 100%;
        padding: 0.5rem;
        border: 1px solid #ccc;
        border-radius: 4px;
    }

    /* ログインボタンのスタイル */
    .btn-login {
        width: 100%;
        padding: 0.5rem;
        background-color: var(--secondary-color);
        color: white;
        border: none;
        border-radius: 4px;
        cursor: pointer;
    }
</style>
