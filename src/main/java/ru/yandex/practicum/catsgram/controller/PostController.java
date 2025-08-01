package ru.yandex.practicum.catsgram.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.catsgram.exception.ParameterNotValidException;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.service.PostService;


import java.util.Collection;
import java.util.Optional;


@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }
    @GetMapping
    public Collection<Post> findAll (

            @RequestParam(defaultValue = "0") int from,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "desc") String sort) {
        // Проверка параметра sort
        if (!sort.equalsIgnoreCase("asc") && !sort.equalsIgnoreCase("desc")) {
            throw new ParameterNotValidException("sort",
                    "Допустимые значения: asc или desc. Получено: " + sort);
        }

        // Проверка параметра size
        if (size <= 0) {
            throw new ParameterNotValidException("size",
                    "Размер должен быть положительным числом. Получено: " + size);
        }

        // Проверка параметра from
        if (from < 0) {
            throw new ParameterNotValidException("from",
                    "Начало выборки не может быть отрицательным. Получено: " + from);
        }

        return postService.findAll(from, size, sort);
    }

    @GetMapping("/{postId}")
    public Optional<Post> findById(@PathVariable long postId) {
        return postService.findPostById(postId);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Post create(@RequestBody Post post) {
        return postService.create(post);
    }

    @PutMapping
    public Post update(@RequestBody Post newPost) {
        return postService.update(newPost);
    }

}