package irvine.oeis.a363;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A363942 High median in the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363942 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A363942() {
    super(1, p -> p.length == 0 ? 0 : p[(p.length - 1) / 2]);
  }
}
