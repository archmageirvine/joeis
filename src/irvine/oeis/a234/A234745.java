package irvine.oeis.a234;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.oeis.a091.A091242;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234745 Blue-code restricted to reducible polynomials over GF(2): a(n) = A193231(A091242(n)).
 * @author Gregory Morse
 */
public class A234745 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234745() {
    super(1, new A091242(), BinaryPolynomial::substituteXPlusOne);
  }
}
