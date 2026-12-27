package irvine.oeis.a265;

import irvine.math.z.Z;

/**
 * A265313 Square array read by ascending antidiagonals, complementary Bell numbers iterated by the Bell transform.
 * @author Gregory Morse
 */
public class A265313 extends A265312 {

  @Override
  protected Z compute(final int n, final int k) {
    return n == k || k == 0 ? Z.ONE : super.compute(n, k).negate();
  }
}
