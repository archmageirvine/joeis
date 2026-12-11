package irvine.oeis.a194;

import irvine.oeis.a081.A081344;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A194280 Inverse permutation to A081344.
 * @author Gregory Morse
 */
public class A194280 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A194280() {
    super(1, new A081344());
  }
}
