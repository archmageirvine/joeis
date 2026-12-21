package irvine.oeis.a383;

import irvine.oeis.PrimeIndexRefinements;

/**
 * A383706 Number of ways to choose disjoint strict integer partitions, one of each prime index of n.
 * @author Gregory Morse
 */
public class A383706 extends PrimeIndexRefinements {

  /** Construct the sequence. */
  public A383706() {
    super(false, A383706::disjoint);
  }
}
