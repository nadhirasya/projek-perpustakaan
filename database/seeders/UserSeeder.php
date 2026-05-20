<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\User;
use Illuminate\Support\Facades\Hash;

class UserSeeder extends Seeder
{
    public function run(): void
    {
        // Jika email sudah ada, tidak akan membuat user baru
        User::firstOrCreate(
            ['email' => 'admin@perpustakaan.com'],
            [
                'name' => 'Admin Perpustakaan',
                'password' => Hash::make('password123'),
                'role' => 'admin'
            ]
        );

        User::firstOrCreate(
            ['email' => 'budi@gmail.com'],
            [
                'name' => 'Budi Anggota',
                'password' => Hash::make('password123'),
<<<<<<< HEAD
                'role' => 'member'
=======
                'role' => 'user'
>>>>>>> 2346ec8 (feat: complete full UAP project structure)
            ]
        );
    }
}