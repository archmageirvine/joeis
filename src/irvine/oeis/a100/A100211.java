package irvine.oeis.a100;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A100211 Inverse to A100208.
 * @author Gregory Morse
 */
public class A100211 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A100211() {
    super(1, new A100208());
  }
}
