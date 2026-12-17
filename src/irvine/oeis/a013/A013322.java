package irvine.oeis.a013;

import irvine.math.z.Z;

/**
 * A013322 Golomb-type sequence over triangular numbers.
 * @author Sean A. Irvine
 */
public class A013322 extends A013189 {

  @Override
  protected Z value(final long n) {
    return Z.valueOf(n).multiply(n + 1).divide2();
  }
}
