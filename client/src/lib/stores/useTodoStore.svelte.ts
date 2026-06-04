import type { Todo } from '$lib/types/TodoType';

export const useTodoStore = (initialTodos: Todo[]) => {
    const todos: Todo[] = $state(initialTodos);

    const completeTodo = async (id: number) => {
        const response = await fetch(`/api/todos/${id}`, {
            method: 'PATCH',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ done: true }),
        });

        if (!response.ok) {
            const error = await response.json();
            alert(error.message);
            return;
        }

        const todo = todos.find((todo) => todo.id === id);
        if (todo) {
            todo.done = true;
        }
    }

    const deleteTodo = async (id: number) => {
        const response = await fetch(`/api/todos/${id}`, {
            method: 'DELETE',
        });

        if (!response.ok) {
            const error = await response.json();
            alert(error.message);
            return;
        }

        const index = todos.findIndex((todo) => todo.id === id);
        if (index !== -1) {
            todos.splice(index, 1);
        }
    }

    return { todos, completeTodo, deleteTodo };
}