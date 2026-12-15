package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294740 Numbers that are the sum of 5 nonzero squares in exactly 6 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294740 extends FiniteSequence {

  /** Construct the sequence. */
  public A294740() {
    super(1, FINITE, FiveSquareCounts.numbers(6));
  }
}
