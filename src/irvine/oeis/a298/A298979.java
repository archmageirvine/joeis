package irvine.oeis.a298;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A298979 Lexicographic first sequence of positive integers such that a(n)*a(n+1) has a digit 9, and no term occurs twice.
 * @author Gregory Morse
 */
public class A298979 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A298979() {
    super(1, 9, true);
  }
}
