package irvine.oeis.a360;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A360472 Inverse permutation to A360470.
 * @author Gregory Morse
 */
public class A360472 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A360472() {
    super(1, new A360470());
  }
}
