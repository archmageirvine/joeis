package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.a275.A275899;

/**
 * A276325 Diagonal indices of Greedy Queens (see A065188).
 * @author Gregory Morse
 */
public class A276325 extends A275899 {

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(x - y);
  }
}
