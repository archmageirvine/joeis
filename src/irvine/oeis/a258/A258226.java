package irvine.oeis.a258;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A258226 Inverse permutation to A258225.
 * @author Gregory Morse
 */
public class A258226 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A258226() {
    super(1, new A258225());
  }
}
