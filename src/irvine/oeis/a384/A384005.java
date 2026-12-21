package irvine.oeis.a384;

import irvine.oeis.PrimeIndexRefinements;

/**
 * A384005 Number of ways to choose disjoint strict integer partitions, one of each conjugate prime index of n.
 * @author Gregory Morse
 */
public class A384005 extends PrimeIndexRefinements {

  /** Construct the sequence. */
  public A384005() {
    super(true, A384005::disjoint);
  }
}
