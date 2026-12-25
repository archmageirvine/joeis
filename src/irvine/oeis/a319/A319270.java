package irvine.oeis.a319;

import irvine.oeis.partition.PrimeIndexMembershipSequence;

/**
 * A319270 Numbers that are 1 or whose prime indices are relatively prime and belong to the sequence, and whose prime multiplicities are also relatively prime.
 * @author Gregory Morse
 */
public class A319270 extends PrimeIndexMembershipSequence {
  /** Construct the sequence. */
  public A319270() {
    super(Mode.RELATIVELY_PRIME);
  }
}
