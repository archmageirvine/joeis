package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294741 Numbers that are the sum of 5 nonzero squares in exactly 7 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294741 extends FiniteSequence {

  /** Construct the sequence. */
  public A294741() {
    super(1, FINITE, FiveSquareCounts.numbers(7));
  }
}
