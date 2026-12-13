package irvine.oeis.a361;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A361480 a(n) is the greatest integer whose binary expansion has the same multiset of run-lengths as that of n.
 * @author Gregory Morse
 */
public class A361480 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A361480() {
    super(0, Mode.GREATEST);
  }
}
