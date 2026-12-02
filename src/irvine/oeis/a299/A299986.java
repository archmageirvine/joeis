package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299986 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 6, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299986 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299986() {
    super(0, 6, false);
  }
}
