package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299974 Lexicographic first sequence of positive integers such that a(n) + a(n+1) has a digit 4, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299974 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299974() {
    super(1, 4, false);
  }
}
