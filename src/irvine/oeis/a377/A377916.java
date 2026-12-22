package irvine.oeis.a377;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A377916 Inverse permutation to A377915.
 * @author Gregory Morse
 */
public class A377916 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A377916() {
    super(1, new A377915());
  }
}
