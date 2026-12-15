package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294743 Numbers that are the sum of 5 nonzero squares in exactly 9 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294743 extends FiniteSequence {

  /** Construct the sequence. */
  public A294743() {
    super(1, FINITE, FiveSquareCounts.numbers(9));
  }
}
