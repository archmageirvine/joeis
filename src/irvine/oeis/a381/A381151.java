package irvine.oeis.a381;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A381151 The order of the 13 cards of one suit such that after Down-SpellUnder dealing the cards are in order; a(n) is the n-th card in the deck.
 * @author Georg Fischer, Gregory Morse
 */
public class A381151 extends FiniteSequence {

  /** Construct the sequence. */
  public A381151() {
    super(1, FINITE, new Z[0]);
    final String[] ranks = {"ace", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten", "jack", "queen", "king"};
    final Deque<Integer> places = new ArrayDeque<>();
    final int[] deck = new int[ranks.length];
    for (int k = 0; k < deck.length; ++k) {
      places.add(k);
    }
    for (int k = 0; k < deck.length; ++k) {
      deck[places.remove()] = k + 1;
      for (int j = 0; j < ranks[k].length() && !places.isEmpty(); ++j) {
        places.add(places.remove());
      }
    }
    for (final int card : deck) {
      add(Z.valueOf(card));
    }
  }
}
