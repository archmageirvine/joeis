package irvine.oeis.a363;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A363486 Low mode in the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363486 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A363486() {
    super(1, p -> extreme(p, false, true));
  }
}
