package irvine.oeis.a101;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A101438 Inverse permutation to A101369.
 * @author Gregory Morse
 */
public class A101438 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A101438() {
    super(1, new A101369());
  }
}
