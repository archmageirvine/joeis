package irvine.oeis.a361;

import irvine.oeis.base.BinaryRunPermutationSequence;

/**
 * A361477 a(n) is the number of integers whose binary expansions have the same multiset of run-lengths as that of n.
 * @author Gregory Morse
 */
public class A361477 extends BinaryRunPermutationSequence {

  /** Construct the sequence. */
  public A361477() {
    super(0, Mode.COUNT);
  }
}
