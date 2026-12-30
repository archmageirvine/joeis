package irvine.oeis.a101;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A101545 Inverse permutation to A101544.
 * @author Gregory Morse
 */
public class A101545 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A101545() {
    super(1, new A101544());
  }
}
