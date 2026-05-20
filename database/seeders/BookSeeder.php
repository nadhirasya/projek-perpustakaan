<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\Book;

class BookSeeder extends Seeder
{
    public function run()
    {
        Book::create([
            'title' => 'My little pony',
            'author' => 'Rachel',
            'description' => 'Cerita fiksi anak-anak',
            'category_id' => 1,
            'year' => 2026, // Tambahkan ini
        ]);

        Book::create([
            'title' => 'Pemrograman Laravel',
            'author' => 'John Doe',
            'description' => 'Buku dasar Laravel untuk pemula',
            'category_id' => 2,
            'year' => 2026, // Tambahkan ini
        ]);

        Book::create([
            'title' => 'Dilan 1990',
            'author' => 'Jane Smith',
            'description' => 'Cerita sejarah yang menarik',
            'category_id' => 3,
            'year' => 2026, // Tambahkan ini
        ]);
    }
}