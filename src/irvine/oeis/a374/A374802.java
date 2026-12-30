package irvine.oeis.a374;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A374802 Inverse permutation to A374801.
 * @author Gregory Morse
 */
public class A374802 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A374802() {
    super(1, new A374801());
  }
}
