package irvine.oeis.a361;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A361479 a(n) is the least integer whose binary expansion has the same multiset of run-lengths as that of n.
 * @author Gregory Morse
 */
public class A361479 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A361479() {
    super(0, Mode.LEAST);
  }
}
