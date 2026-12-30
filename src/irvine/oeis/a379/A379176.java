package irvine.oeis.a379;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A379176 Inverse permutation to A379175.
 * @author Gregory Morse
 */
public class A379176 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A379176() {
    super(0, new A379175());
  }
}
