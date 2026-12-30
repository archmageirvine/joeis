package irvine.oeis.a266;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A266406 Inverse permutation to A266405.
 * @author Gregory Morse
 */
public class A266406 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A266406() {
    super(1, new A266405());
  }
}
