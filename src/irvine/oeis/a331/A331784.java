package irvine.oeis.a331;

import irvine.oeis.partition.PrimeIndexMembershipSequence;

/**
 * A331784 Lexicographically earliest sequence of positive integers that have at most one prime index already in the sequence, counting multiplicity.
 * @author Gregory Morse
 */
public class A331784 extends PrimeIndexMembershipSequence {
  /** Construct the sequence. */
  public A331784() {
    super(Mode.AT_MOST_ONE);
  }
}
