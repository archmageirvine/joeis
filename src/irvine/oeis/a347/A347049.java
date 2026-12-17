package irvine.oeis.a347;

import irvine.math.z.Z;

/**
 * A347049 Number of odd-length ordered factorizations of n with integer alternating product.
 * @author Gregory Morse
 */
public class A347049 extends A347048 {

  @Override
  protected Z count(final Z[] even, final Z[] odd) {
    Z sum = Z.ZERO;
    for (int k = 0; k < Math.min(even.length, odd.length - 1); ++k) {
      sum = sum.add(even[k].multiply(odd[k + 1]));
    }
    return sum;
  }
}
