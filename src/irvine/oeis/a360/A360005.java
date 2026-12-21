package irvine.oeis.a360;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A360005 Two times the median of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A360005 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A360005() {
    super(2, p -> median2(p));
  }
}
