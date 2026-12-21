package irvine.oeis.a384;

import irvine.oeis.PrimeIndexRefinements;

/**
 * A384394 Number of proper ways to choose disjoint strict integer partitions, one of each conjugate prime index of n.
 * @author Gregory Morse
 */
public class A384394 extends PrimeIndexRefinements {

  /** Construct the sequence. */
  public A384394() {
    super(true, A384394::proper);
  }
}
