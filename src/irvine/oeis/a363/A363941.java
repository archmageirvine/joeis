package irvine.oeis.a363;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A363941 Low median in the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363941 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A363941() {
    super(1, p -> p.length == 0 ? 0 : p[p.length / 2]);
  }
}
