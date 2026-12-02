package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299982 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 2, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299982 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299982() {
    super(0, 2, false);
  }
}
