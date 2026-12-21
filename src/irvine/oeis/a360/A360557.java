package irvine.oeis.a360;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360557 Numbers &gt; 1 whose sorted first differences of 0-prepended prime indices have non-integer median.
 * @author Gregory Morse
 */
public class A360557 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360557() {
    super(false, p -> (PrimeIndexStatistics.gapMedian2(p) & 1) != 0);
  }
}
