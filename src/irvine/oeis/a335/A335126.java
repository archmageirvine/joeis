package irvine.oeis.a335;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A335126 A multiset whose multiplicities are the prime indices of n is inseparable.
 * @author Gregory Morse
 */
public class A335126 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A335126() {
    super(false, p -> 2L * p[0] > sum(p) + 1);
  }
}
