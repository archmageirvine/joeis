package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299973 Lexicographic first sequence of positive integers such that a(n) + a(n+1) has a digit 3, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299973 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299973() {
    super(1, 3, false);
  }
}
