package irvine.oeis.a266;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A266816 Numbers whose arithmetic derivative is equal to the product of their digits.
 * @author Gregory Morse
 */
public class A266816 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    return d.equals(Functions.DIGIT_PRODUCT.z(n));
  }
}
