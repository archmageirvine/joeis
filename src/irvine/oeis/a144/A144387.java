package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A144387 Triangle read by rows: row n gives the coefficients in the expansion of Sum_{j=0..n} A000040(j+1)*x^j*(1 - x)^(n - j).
 * @author Gregory Morse
 */
public class A144387 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A144387() {
    super(0, 0, n -> bernstein(n, j -> Functions.PRIME.z(j + 1)));
  }
}
