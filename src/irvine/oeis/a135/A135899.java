package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135899 Triangle, read by rows equal to the matrix product P*R^-1*P, where P = A135880 and R = A135894; P*R^-1*P equals triangle Q=A135885 shifted down one row.
 * @author Gregory Morse
 */
public class A135899 extends Triangle {

  private final A135885 mSource = new A135885();

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : mSource.get(n - 1, k);
  }
}
