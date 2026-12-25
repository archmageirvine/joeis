package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A104557 Triangle T, read by rows, such that the unsigned columns of the matrix inverse when read downwards equals the rows of T read backwards, with T(n,n)=1 and T(n,n-1) = floor((n+1)/2)*floor((n+2)/2).
 * @author Gregory Morse
 */
public class A104557 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 1) {
      return Z.ONE;
    }
    if (k == 0) {
      return Functions.FACTORIAL.z(n);
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return get(n - 1, k).multiply(n).add(get(n - 2, k - 2));
  }
}
