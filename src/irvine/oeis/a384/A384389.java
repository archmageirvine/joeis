package irvine.oeis.a384;

import irvine.oeis.PrimeIndexRefinements;

/**
 * A384389 Number of proper ways to choose disjoint strict integer partitions of each prime index of n.
 * @author Gregory Morse
 */
public class A384389 extends PrimeIndexRefinements {

  /** Construct the sequence. */
  public A384389() {
    super(false, A384389::proper);
  }
}
