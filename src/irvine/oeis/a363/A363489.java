package irvine.oeis.a363;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A363489 Rounded mean of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A363489 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A363489() {
    super(1, p -> p.length == 0 ? 0 : mean(p).bankersRound().longValueExact());
  }
}
