package irvine.oeis.a294;

import irvine.oeis.FiniteSequence;
import irvine.oeis.FiveSquareCounts;

/**
 * A294675 Numbers that are the sum of 5 nonzero squares in exactly 1 way.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A294675 extends FiniteSequence {

  /** Construct the sequence. */
  public A294675() {
    super(1, FINITE, FiveSquareCounts.numbers(1));
  }
}
