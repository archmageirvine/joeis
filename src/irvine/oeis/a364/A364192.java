package irvine.oeis.a364;

import irvine.oeis.PrimeIndexStatistics;

/**
 * A364192 High (i.e., greatest) co-mode in the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A364192 extends PrimeIndexStatistics {

  /** Construct the sequence. */
  public A364192() {
    super(1, p -> extreme(p, true, false));
  }
}
