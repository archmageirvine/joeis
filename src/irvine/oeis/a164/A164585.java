package irvine.oeis.a164;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A164585 Generalized rhombic triangle.
 * @author Gregory Morse
 */
public class A164585 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : get(n - 1, k - 1).add(get(n - 2, k - 1)).add(get(n - 3, k))
      .add(get(n - 2, k + 1)).add(get(n - 1, k + 1));
  }
}
