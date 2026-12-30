package irvine.oeis.a397;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A397727 Inverse permutation to A397726.
 * @author Gregory Morse
 */
public class A397727 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A397727() {
    super(0, new A397726());
  }
}
