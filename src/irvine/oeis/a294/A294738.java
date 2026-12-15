package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294738 Numbers that are the sum of 5 nonzero squares in exactly 4 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294738 extends FiniteSequence {

  /** Construct the sequence. */
  public A294738() {
    super(1, FINITE, FiveSquareCounts.numbers(4));
  }
}
