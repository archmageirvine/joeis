package irvine.oeis.a266;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A266352 Inverse permutation to A266351.
 * @author Gregory Morse
 */
public class A266352 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A266352() {
    super(1, new A266351());
  }
}
