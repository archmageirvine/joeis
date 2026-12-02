package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299970 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 0, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299970 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299970() {
    super(0, 0, false);
  }
}
