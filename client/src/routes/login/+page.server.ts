import { fail } from '@sveltejs/kit';
import type { Actions } from './$types';

export const actions: Actions = {
    default: async ({ request, fetch }) => {

        const data = await request.formData();
        const username = data.get('username') as string;
        const password = data.get('password') as string;

        const response = await fetch('/api/users/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                username,
                password,
            }),
        });

        const json = await response.json();

        // 失敗時はエラー
        if (!response.ok) {
            return fail(401, { message: json.message });
        }

        // 成功時
        return { success: true, ...json };
    }
};