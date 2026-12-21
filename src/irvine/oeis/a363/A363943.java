package irvine.oeis.a363;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A363943 Mean of the multiset of prime indices of n, rounded down.
 * @author Gregory Morse
 */
public class A363943 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A363943() {
    super(1, p -> p.length == 0 ? 0 : mean(p).longValue());
  }
}
