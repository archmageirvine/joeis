package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294742 Numbers that are the sum of 5 nonzero squares in exactly 8 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294742 extends FiniteSequence {

  /** Construct the sequence. */
  public A294742() {
    super(1, FINITE, FiveSquareCounts.numbers(8));
  }
}
