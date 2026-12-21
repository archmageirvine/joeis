package irvine.oeis.a363;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A363487 High mode in the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363487 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A363487() {
    super(1, p -> extreme(p, true, true));
  }
}
