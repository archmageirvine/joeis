package irvine.oeis.a361;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A361641 Inverse permutation to A361640.
 * @author Gregory Morse
 */
public class A361641 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A361641() {
    super(0, new A361640());
  }
}
