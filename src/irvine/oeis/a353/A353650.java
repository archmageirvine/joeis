package irvine.oeis.a353;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A353650 Inverse permutation to A353649.
 * @author Gregory Morse
 */
public class A353650 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A353650() {
    super(0, new A353649());
  }
}
