package irvine.oeis.a372;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A372132 Inverse permutation to A372130.
 * @author Gregory Morse
 */
public class A372132 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A372132() {
    super(1, new A372130());
  }
}
