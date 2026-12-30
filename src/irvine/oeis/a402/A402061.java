package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A402061 Triangle read by rows: Sprugnoli array ( 1/(1 - x), x*(1 + x)/(1 - x), x/(1 - x^2) ).
 * @author Gregory Morse
 */
public class A402061 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (k < 2) {
      return k == 0 ? Z.ONE : Z.valueOf(2L * n - 1);
    }
    return get(n - 2, k - 2).add(get(n - 2, k));
  }
}
