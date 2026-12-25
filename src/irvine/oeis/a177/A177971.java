package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A177971 Triangle of polynomial coefficients: p(x,n) = (1 - 2x)^(n + 1)*(1 + Sum_{k&gt;=1} 2^(k - 1)*k^n*x^k).
 * @author Gregory Morse
 */
public class A177971 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A177971() {
    super(0, 0, n -> difference(n + 1, n + 1, 2, j -> j == 0 ? Z.ONE : Z.valueOf(j).pow(n).shiftLeft(j - 1)));
  }
}
