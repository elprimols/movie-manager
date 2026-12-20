package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class MovieManagerTest {

    String movie1 = "Бладшот";
    String movie2 = "Вперёд";
    String movie3 = "Отель Белград";
    String movie4 = "Джентльмены";
    String movie5 = "Человек-невидимка";
    String movie6 = "Тролли. Мировой тур";
    String movie7 = "Номер один";
    String movie8 = "Интерстеллар";

    @Test
    void shouldFindAllWhenEmpty() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldAddOneMovie() {
        MovieManager manager = new MovieManager();

        manager.add(movie1);

        String[] expected = {movie1};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindAllMovies() {
        MovieManager manager = new MovieManager();

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);

        String[] expected = {movie1, movie2, movie3};
        String[] actual = manager.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWhenEmpty() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastBelowDefaultLimit() {
        MovieManager manager = new MovieManager();

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);
        manager.add(movie4);

        String[] expected = {movie4, movie3, movie2, movie1};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastEqualDefaultLimit() {
        MovieManager manager = new MovieManager();

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);
        manager.add(movie4);
        manager.add(movie5);

        String[] expected = {movie5, movie4, movie3, movie2, movie1};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastAboveDefaultLimit() {
        MovieManager manager = new MovieManager();

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);
        manager.add(movie4);
        manager.add(movie5);
        manager.add(movie6);

        String[] expected = {movie6, movie5, movie4, movie3, movie2};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastBelowCustomLimit() {
        MovieManager manager = new MovieManager(3);

        manager.add(movie1);
        manager.add(movie2);

        String[] expected = {movie2, movie1};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastEqualCustomLimit() {
        MovieManager manager = new MovieManager(3);

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);

        String[] expected = {movie3, movie2, movie1};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastAboveCustomLimit() {
        MovieManager manager = new MovieManager(3);

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);
        manager.add(movie4);

        String[] expected = {movie4, movie3, movie2};
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldFindLastWithLimitSeven() {
        MovieManager manager = new MovieManager(7);

        manager.add(movie1);
        manager.add(movie2);
        manager.add(movie3);
        manager.add(movie4);
        manager.add(movie5);
        manager.add(movie6);
        manager.add(movie7);
        manager.add(movie8);

        String[] expected = {
                movie8, movie7, movie6, movie5,
                movie4, movie3, movie2
        };
        String[] actual = manager.findLast();

        assertArrayEquals(expected, actual);
    }
}