package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299981 Lexicographic first sequence of positive integers such that a(n)*a(n+1) has a digit 1, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299981 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299981() {
    super(1, 1, true);
  }
}
