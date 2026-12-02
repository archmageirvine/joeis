package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299978 Lexicographic first sequence of positive integers such that a(n) + a(n+1) has a digit 8, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299978 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299978() {
    super(1, 8, false);
  }
}
