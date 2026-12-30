package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371237 Inverse permutation to A371236.
 * @author Gregory Morse
 */
public class A371237 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371237() {
    super(1, new A371236());
  }
}
