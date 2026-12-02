package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299988 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 8, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299988 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299988() {
    super(0, 8, false);
  }
}
