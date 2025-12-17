package com.example.onlinevotingsystem

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels // FIX: This is the missing import
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onlinevotingsystem.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: LanguageAdapter

    private val repository = VotingRepository()
    private val viewModel: VotingViewModel by viewModels {
        // FIX: The use of the factory ensures correct ViewModel creation
        VotingViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupObservers()
        setupLogoutButton()
    }

    private fun setupRecyclerView() {
        adapter = LanguageAdapter { language ->
            showVoteConfirmationDialog(language)
        }
        binding.rvLanguages.layoutManager = LinearLayoutManager(this)
        binding.rvLanguages.adapter = adapter
    }

    private fun setupObservers() {
        viewModel.languages.observe(this) { languages ->
            adapter.submitList(languages)
        }

        lifecycleScope.launch {
            viewModel.userVotedLanguageId.collectLatest { votedId ->
                adapter.setVotedLanguageId(votedId)
            }
        }

        viewModel.message.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_LONG).show()
                viewModel.clearMessage()
            }
        }
    }

    private fun showVoteConfirmationDialog(language: ProgrammingLanguage) {
        val message = if (language.id == viewModel.userVotedLanguageId.value) {
            "You have already voted for ${language.name}."
        } else {
            "Are you sure you want to vote for ${language.name}?"
        }

        AlertDialog.Builder(this)
            .setTitle("Confirm Vote")
            .setMessage(message)
            .setPositiveButton("Vote") { _, _ ->
                viewModel.castVote(language)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun setupLogoutButton() {
        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            // FIX: This section requires the Intent and flags (which are resolved by imports and standard Android classes)
            val intent = Intent(this, AuthActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}