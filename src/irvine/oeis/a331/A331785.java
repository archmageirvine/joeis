package irvine.oeis.a331;

import irvine.oeis.partition.PrimeIndexMembershipSequence;

/**
 * A331785 Lexicographically earliest sequence containing 1 and all positive integers with exactly one prime index already in the sequence, counting multiplicity.
 * @author Gregory Morse
 */
public class A331785 extends PrimeIndexMembershipSequence {
  /** Construct the sequence. */
  public A331785() {
    super(Mode.ONE);
  }
}
