package irvine.oeis.a397;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A397729 Inverse permutation to A397728.
 * @author Gregory Morse
 */
public class A397729 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A397729() {
    super(0, new A397728());
  }
}
