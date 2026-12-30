package irvine.oeis.a374;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A374790 Inverse permutation to A374789.
 * @author Gregory Morse
 */
public class A374790 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A374790() {
    super(0, new A374789());
  }
}
