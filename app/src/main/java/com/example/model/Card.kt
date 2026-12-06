package com.example.model

import java.io.Serializable

enum class Suit(val symbol: String, val isRed: Boolean) {
  SPADES("♠", false),
  HEARTS("♥", true),
  DIAMONDS("♦", true),
  CLUBS("♣", false)
}

enum class Rank(val rankName: String, val value: Int) {
  ACE("A", 1),
  TWO("2", 2),
  THREE("3", 3),
  FOUR("4", 4),
  FIVE("5", 5),
  SIX("6", 6),
  SEVEN("7", 7),
  EIGHT("8", 8),
  NINE("9", 9),
  TEN("10", 10),
  JACK("J", 11),
  QUEEN("Q", 12),
  KING("K", 13)
}

data class Card(
  val id: String = java.util.UUID.randomUUID().toString(),
  val suit: Suit,
  val rank: Rank,
  val isFaceUp: Boolean = true
) : Serializable {
  val scoreValue: Int
    get() = when (rank) {
      Rank.ACE -> 15
      Rank.TWO -> if (suit == Suit.SPADES) 50 else 20
      Rank.QUEEN -> if (suit == Suit.HEARTS) 50 else 10
      Rank.JACK, Rank.KING, Rank.TEN -> 10
      else -> rank.value
    }
}
