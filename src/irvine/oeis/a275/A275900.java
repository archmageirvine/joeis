package irvine.oeis.a275;

import irvine.math.z.Z;

/**
 * A275900 Following the successive antidiagonals in A065188, let the n-th queen appear in square (x(n),y(n)); sequence gives y(n).
 * @author Gregory Morse
 */
public class A275900 extends A275899 {

  @Override
  protected Z value(final long x, final long y) {
    return Z.valueOf(y);
  }
}
