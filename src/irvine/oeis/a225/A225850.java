package irvine.oeis.a225;

import irvine.oeis.a167.A167151;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A225850 Inverse of permutation in A167151.
 * @author Gregory Morse
 */
public class A225850 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A225850() {
    super(0, new A167151());
  }
}
