package irvine.oeis.a303;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A303776 Inverse permutation to A303775.
 * @author Gregory Morse
 */
public class A303776 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A303776() {
    super(0, new A303775());
  }
}
