package irvine.oeis.a360;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A360555 Two times the median of the first differences of the 0-prepended prime indices of n &gt; 1.
 * @author Gregory Morse
 */
public class A360555 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A360555() {
    super(2, p -> gapMedian2(p));
  }
}
