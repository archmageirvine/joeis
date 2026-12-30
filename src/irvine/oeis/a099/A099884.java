package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A099884 XOR difference triangle of the powers of 2, read by rows; Square array A(row,col): A(0,col) = 2^col, A(row,col) = A048724(A(row-1, col)) for row &gt; 0, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A099884 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return Z.ONE.shiftLeft(n);
    }
    final Z t = get(n - 1, k - 1);
    return t.xor(t.multiply2());
  }
}
