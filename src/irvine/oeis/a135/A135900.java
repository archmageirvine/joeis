package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135900 Triangle, read by rows equal to the matrix product R^-1*Q, where Q = A135885 and R = A135894; R^-1*Q equals triangle R shifted down one row.
 * @author Gregory Morse
 */
public class A135900 extends Triangle {

  private final A135894 mSource = new A135894();

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : mSource.get(n - 1, k);
  }
}
