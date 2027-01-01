package irvine.oeis.a258;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A258335 Inverse permutation to A258334.
 * @author Gregory Morse
 */
public class A258335 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A258335() {
    super(1, new A258334());
  }
}
