package irvine.oeis.a298;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A298974 Lexicographic first sequence of positive integers such that a(n)*a(n+1) has a digit 4, and no term occurs twice.
 * @author Gregory Morse
 */
public class A298974 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A298974() {
    super(1, 4, true);
  }
}
