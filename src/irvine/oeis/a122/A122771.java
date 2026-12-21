package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A122771 Triangle read by rows, 0 &lt;= k &lt;= n: T(n,k) is the coefficient of x^k in the characteristic polynomial of I + A^(-1), where A is the n-step Fibonacci companion matrix and I is the identity matrix.
 * @author Gregory Morse
 */
public class A122771 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A122771() {
    super(0, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf((i == j ? 1 : 0) + (i == 1 ? (j == n ? 1 : -1) : i == j + 1 ? 1 : 0));
  }
}
