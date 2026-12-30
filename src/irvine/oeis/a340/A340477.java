package irvine.oeis.a340;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A340477 Inverse permutation to A340401.
 * @author Gregory Morse
 */
public class A340477 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A340477() {
    super(0, new A340401());
  }
}
