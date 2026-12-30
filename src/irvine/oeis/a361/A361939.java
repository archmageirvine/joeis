package irvine.oeis.a361;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A361939 Inverse permutation to A361748.
 * @author Gregory Morse
 */
public class A361939 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A361939() {
    super(1, new A361748());
  }
}
