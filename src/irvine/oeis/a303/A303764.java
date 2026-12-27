package irvine.oeis.a303;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A303764 Inverse permutation to A303763.
 * @author Gregory Morse
 */
public class A303764 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A303764() {
    super(0, new A303763());
  }
}
