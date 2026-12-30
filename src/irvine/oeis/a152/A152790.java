package irvine.oeis.a152;

import irvine.math.z.Z;

/**
 * A152790 Triangle T, read by rows, where g.f. of row n of matrix power T^(2^n) = (2^(2n-1) + y)*y^(n-1) for n&gt;0.
 * @author Gregory Morse
 */
public class A152790 extends A152285 {

  @Override
  protected Z exponent(final int n) {
    return Z.ONE.shiftLeft(n);
  }

  @Override
  protected Z subdiagonal(final int n) {
    return Z.ONE.shiftLeft(2 * n - 1);
  }
}
