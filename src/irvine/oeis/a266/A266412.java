package irvine.oeis.a266;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A266412 Inverse permutation to A266411.
 * @author Gregory Morse
 */
public class A266412 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A266412() {
    super(1, new A266411());
  }
}
