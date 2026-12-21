package irvine.oeis.a360;

import irvine.oeis.PrimeIndexPredicateSequence;
import irvine.oeis.PrimeIndexStatistics;

/**
 * A360556 Numbers &gt; 1 whose first differences of 0-prepended prime indices have integer median.
 * @author Gregory Morse
 */
public class A360556 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A360556() {
    super(false, p -> (PrimeIndexStatistics.gapMedian2(p) & 1) == 0);
  }
}
