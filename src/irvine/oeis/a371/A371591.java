package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371591 Inverse permutation to A371590.
 * @author Gregory Morse
 */
public class A371591 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371591() {
    super(0, new A371590());
  }
}
