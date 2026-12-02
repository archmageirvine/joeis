package irvine.oeis.a298;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A298975 Lexicographic first sequence of positive integers such that a(n)*a(n+1) has a digit 5, and no term occurs twice.
 * @author Gregory Morse
 */
public class A298975 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A298975() {
    super(1, 5, true);
  }
}
