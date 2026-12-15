package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294739 Numbers that are the sum of 5 nonzero squares in exactly 5 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294739 extends FiniteSequence {

  /** Construct the sequence. */
  public A294739() {
    super(1, FINITE, FiveSquareCounts.numbers(5));
  }
}
