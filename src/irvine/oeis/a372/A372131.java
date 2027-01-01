package irvine.oeis.a372;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A372131 Inverse permutation to A372129.
 * @author Gregory Morse
 */
public class A372131 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A372131() {
    super(0, new A372129());
  }
}
