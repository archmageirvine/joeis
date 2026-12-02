package irvine.oeis.a299;

import irvine.oeis.GreedyAdjacentDigitSequence;

/**
 * A299985 Lexicographic first sequence of nonnegative integers such that a(n) + a(n+1) has a digit 5, and no term occurs twice.
 * @author Gregory Morse
 */
public class A299985 extends GreedyAdjacentDigitSequence {

  /** Construct the sequence. */
  public A299985() {
    super(0, 5, false);
  }
}
