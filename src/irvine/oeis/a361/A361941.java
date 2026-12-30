package irvine.oeis.a361;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A361941 Inverse permutation to A361927.
 * @author Gregory Morse
 */
public class A361941 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A361941() {
    super(1, new A361927());
  }
}
