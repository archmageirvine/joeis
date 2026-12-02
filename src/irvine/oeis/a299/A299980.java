package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299980 Lexicographic first sequence of positive integers such that a(n)*a(n+1) has a digit 0, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299980 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299980() {
    super(1, 0, true);
  }
}
