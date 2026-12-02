package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299984 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 4, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299984 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299984() {
    super(0, 4, false);
  }
}
