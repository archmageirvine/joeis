package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299996 Lexicographic first sequence of positive integers such that a(n)*a(n+1) has a digit 6, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299996 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299996() {
    super(1, 6, true);
  }
}
