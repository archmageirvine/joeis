package irvine.oeis.a318;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A318685 Triangle read by rows: T(0,0) = 1; T(n,k) = 2 T(n-1,k) - 3 T(n-1,k-1) + T(n-1,k-2) for k = 0..2n; T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A318685 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A318685() {
    super(0, 0, n -> power(Polynomial.create(2, -3, 1), n));
  }
}
