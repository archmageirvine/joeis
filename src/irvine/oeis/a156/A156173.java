package irvine.oeis.a156;

import irvine.oeis.QFactorialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156173 A q-factorial type triangle sequence: t(n,m)=Product[Sum[(m + 1)^i, {i, 0, k - 1}], {k, 1, n}].
 * @author Gregory Morse
 */
public class A156173 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156173() {
    super(1, 1, 1, (n, k) -> QFactorialPolynomials.evaluate(n, k + 1L));
  }
}
