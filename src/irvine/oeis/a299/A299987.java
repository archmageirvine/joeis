package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299987 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 7, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299987 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299987() {
    super(0, 7, false);
  }
}
