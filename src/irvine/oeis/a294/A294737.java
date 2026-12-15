package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294737 Numbers that are the sum of 5 nonzero squares in exactly 3 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294737 extends FiniteSequence {

  /** Construct the sequence. */
  public A294737() {
    super(1, FINITE, FiveSquareCounts.numbers(3));
  }
}
