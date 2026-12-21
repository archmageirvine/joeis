package irvine.oeis.a294;

import irvine.oeis.gf.PowerSumCoefficientSequence;

/**
 * A294071 Number of ordered ways of writing n^2 as a sum of n squares &gt; 1.
 * @author Gregory Morse
 */
public class A294071 extends PowerSumCoefficientSequence {

  /** Construct the sequence. */
  public A294071() {
    super(0, 2, 2, false, n -> n, n -> Math.multiplyExact(n, n));
  }
}
