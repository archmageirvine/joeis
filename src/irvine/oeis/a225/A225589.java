package irvine.oeis.a225;

import irvine.oeis.a217.A217122;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A225589 Inverse of permutation in A217122.
 * @author Gregory Morse
 */
public class A225589 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A225589() {
    super(1, new A217122());
  }
}
