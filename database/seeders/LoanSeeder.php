<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\Loan;

class LoanSeeder extends Seeder
{
    public function run(): void
    {
        Loan::create([
            'user_id' => 1,
            'book_id' => 1,
            'loan_date' => now(),
            'return_date' => null,
            'status' => 'dipinjam'
        ]);

        Loan::create([
            'user_id' => 2,
            'book_id' => 2,
            'loan_date' => now(),
            'return_date' => now(),
            'status' => 'dikembalikan'
        ]);
    }
}