package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299972 Lexicographic first sequence of positive integers such that a(n) + a(n+1) has a digit 2, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299972 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299972() {
    super(1, 2, false);
  }
}
