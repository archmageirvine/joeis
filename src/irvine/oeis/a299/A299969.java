package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299969 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 9, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299969 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299969() {
    super(0, 9, false);
  }
}
