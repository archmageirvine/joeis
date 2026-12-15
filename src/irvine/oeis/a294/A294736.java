package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294736 Numbers that are the sum of 5 nonzero squares in exactly 2 ways.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294736 extends FiniteSequence {

  /** Construct the sequence. */
  public A294736() {
    super(1, FINITE, FiveSquareCounts.numbers(2));
  }
}
