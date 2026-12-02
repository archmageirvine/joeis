package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299979 Lexicographic first sequence of positive integers such that a(n) + a(n+1) has a digit 9, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299979 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299979() {
    super(1, 9, false);
  }
}
