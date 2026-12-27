package irvine.oeis.a303;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A303774 Inverse permutation to A303773.
 * @author Gregory Morse
 */
public class A303774 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A303774() {
    super(0, new A303773());
  }
}
