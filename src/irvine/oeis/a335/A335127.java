package irvine.oeis.a335;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A335127 A multiset whose multiplicities are the prime indices of n is separable.
 * @author Gregory Morse
 */
public class A335127 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A335127() {
    super(true, p -> 2L * p[0] <= sum(p) + 1);
  }
}
