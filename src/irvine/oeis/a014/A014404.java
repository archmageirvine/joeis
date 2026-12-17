package irvine.oeis.a014;

import irvine.oeis.games.PokerHands;

/**
 * A014404 Number of ways of getting 5 of a kind, straight flush, 4 of a kind, full house, other flush, other straight, 3 of a kind, 2 pair, a pair or no pair in 5-card poker when joker is wild.
 * @author Sean A. Irvine
 */
public class A014404 extends PokerHands {

  /** Construct the sequence. */
  public A014404() {
    super(1, Deck.JOKER, false, false, true);
  }
}

