package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.triangle.CharacteristicPolynomialTriangle;

/**
 * A140882 Triangle by rows with row n formed by coefficients of the characteristic polynomial of the n X n tridiagonal matrix with m_{i,i} = 2 for i=1..n, m_{i,i-1} = m_{i,i+1} = -1 for i=2..n-1, and m_{1,2} = m_{n,n-1} = -2.
 * @author Gregory Morse
 */
public class A140882 extends CharacteristicPolynomialTriangle {

  /** Construct the sequence. */
  public A140882() {
    super(0, 1);
  }

  @Override
  protected Z entry(final int n, final int i, final int j) {
    return Z.valueOf(i == j ? 2 : Math.abs(i - j) == 1 ? (i == 1 || i == n ? -2 : -1) : 0);
  }
}
