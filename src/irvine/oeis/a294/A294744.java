package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294744 Numbers that are the sum of 5 nonzero squares in exactly 10 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294744 extends FiniteSequence {

  /** Construct the sequence. */
  public A294744() {
    super(1, FINITE, FiveSquareCounts.numbers(10));
  }
}
