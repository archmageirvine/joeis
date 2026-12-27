package irvine.oeis.a303;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A303766 Inverse permutation to A303765.
 * @author Gregory Morse
 */
public class A303766 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A303766() {
    super(0, new A303765());
  }
}
