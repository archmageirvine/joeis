package irvine.oeis.a002;

import irvine.oeis.games.PokerHands;

/**
 * A002806 Number of ways of getting nothing, a pair, 2 pair, 3 of a kind, other straight, other flush, full house, 4 of a kind, other straight flush, or a royal flush in 5-card poker.
 * @author Sean A. Irvine
 */
public class A002806 extends PokerHands {

  /** Construct the sequence. */
  public A002806() {
    super(1, Deck.STANDARD, true, true, true);
  }
}

