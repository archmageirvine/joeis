package irvine.oeis.a352;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A352714 Inverse permutation to A352713.
 * @author Gregory Morse
 */
public class A352714 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A352714() {
    super(0, new A352713());
  }
}
