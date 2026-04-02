<?php

namespace Database\Seeders;

use App\Models\Category;
use Illuminate\Database\Seeder;

class CategorySeeder extends Seeder
{
    public function run(): void
    {
        Category::insert([
            ['name' => 'Fiksi', 'description' => 'Buku karangan imajinatif seperti novel dan cerpen.'],
            ['name' => 'Sains & Teknologi', 'description' => 'Buku pengetahuan alam, komputer, dan teknologi.'],
            ['name' => 'Sejarah', 'description' => 'Buku tentang peristiwa masa lampau.'],
        ]);
    }
}