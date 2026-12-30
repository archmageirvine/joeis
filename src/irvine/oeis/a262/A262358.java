package irvine.oeis.a262;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A262358 Inverse permutation to A262356.
 * @author Gregory Morse
 */
public class A262358 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A262358() {
    super(1, new A262356());
  }
}
