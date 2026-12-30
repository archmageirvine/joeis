package irvine.oeis.a244;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A244732 Inverse permutation to A244724.
 * @author Gregory Morse
 */
public class A244732 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A244732() {
    super(1, new A244724());
  }
}
