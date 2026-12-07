package irvine.oeis.a234;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a054.A054429;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234026 Permutation of nonnegative integers: a(n) = A193231(A054429(n)).
 * @author Gregory Morse
 */
public class A234026 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234026() {
    super(0, new A054429().prepend(0), BinaryPolynomial::substituteXPlusOne);
  }
}
