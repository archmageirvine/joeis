package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135898 Triangle, read by rows equal to the matrix product P^-1*R, where P = A135880 and R = A135894; P^-1*R equals triangle P shifted right one column.
 * @author Gregory Morse
 */
public class A135898 extends Triangle {

  private final A135880 mSource = new A135880();

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : mSource.get(n - 1, k - 1);
  }
}
