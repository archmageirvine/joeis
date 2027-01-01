package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.a275.A275899;

/**
 * A276324 Antidiagonal indices of Greedy Queens (see A065188).
 * @author Gregory Morse
 */
public class A276324 extends A275899 {

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(x + y - 1);
  }
}
