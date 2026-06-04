import { browser } from '$app/environment';
import type { User } from '$lib/types/UserType';

export const useAuthStore = () => {

    let initialUser = { accessToken: '', username: '' };

    if (browser) {
        const storedUser = localStorage.getItem('user');
        initialUser = storedUser ? JSON.parse(storedUser) : { accessToken: '', username: '' };
    }

    let loginUser: User = $state(initialUser);

    const setLoginStatus = (user: User) => {
        loginUser.accessToken = user.accessToken;
        loginUser.username = user.username;
        localStorage.setItem('user', JSON.stringify(user));
    }

    const setLogout = () => {
        loginUser.accessToken = '';
        loginUser.username = '';
        localStorage.removeItem('user');
    }

    return {
        loginUser,
        setLoginStatus,
        setLogout
    }
}