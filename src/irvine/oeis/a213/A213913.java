package irvine.oeis.a213;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A213913 Inverse permutation of A213912.
 * @author Gregory Morse
 */
public class A213913 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A213913() {
    super(1, new A213912());
  }
}
