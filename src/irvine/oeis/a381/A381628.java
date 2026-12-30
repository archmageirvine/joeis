package irvine.oeis.a381;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A381628 Inverse permutation to A381627.
 * @author Gregory Morse
 */
public class A381628 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A381628() {
    super(0, new A381627());
  }
}
