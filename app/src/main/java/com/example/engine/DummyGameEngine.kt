package com.example.engine

import com.example.model.Card
import com.example.model.Meld
import com.example.model.Rank
import com.example.model.Suit

object DummyGameEngine {

  fun createStandardDeck(): List<Card> {
    val deck = mutableListOf<Card>()
    for (suit in Suit.values()) {
      for (rank in Rank.values()) {
        deck.add(Card(suit = suit, rank = rank, isFaceUp = false))
      }
    }
    return deck.shuffled()
  }

  fun isValidSet(cards: List<Card>): Boolean {
    if (cards.size < 3 || cards.size > 4) return false
    val firstRank = cards[0].rank
    if (!cards.all { it.rank == firstRank }) return false
    // All cards must have unique suits
    val suits = cards.map { it.suit }.toSet()
    return suits.size == cards.size
  }

  fun isValidStraight(cards: List<Card>): Boolean {
    if (cards.size < 3) return false
    val firstSuit = cards[0].suit
    if (!cards.all { it.suit == firstSuit }) return false
    
    val sortedValues = cards.map { it.rank.value }.sorted()
    for (i in 0 until sortedValues.size - 1) {
      if (sortedValues[i + 1] != sortedValues[i] + 1) return false
    }
    return true
  }

  fun isValidMeld(cards: List<Card>): Boolean {
    return isValidSet(cards) || isValidStraight(cards)
  }

  fun calculateHandScore(handCards: List<Card>): Int {
    return handCards.sumOf { it.scoreValue }
  }
}
