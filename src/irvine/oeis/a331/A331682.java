package irvine.oeis.a331;

import irvine.oeis.partition.PrimeIndexMembershipSequence;

/**
 * A331682 One and all numbers whose prime indices are pairwise coprime and already belong to the sequence, where a singleton is always considered to be coprime.
 * @author Gregory Morse
 */
public class A331682 extends PrimeIndexMembershipSequence {
  /** Construct the sequence. */
  public A331682() {
    super(Mode.PAIRWISE);
  }
}
