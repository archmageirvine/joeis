package irvine.oeis.a372;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A372658 Inverse permutation to A372657.
 * @author Gregory Morse
 */
public class A372658 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A372658() {
    super(0, new A372657());
  }
}
