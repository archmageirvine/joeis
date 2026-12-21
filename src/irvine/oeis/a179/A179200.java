package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a158.A158260;

/**
 * A179200 E.g.f. equals the real part of the i-th iteration of (x + x^2), where i=sqrt(-1).
 * @author Gregory Morse
 */
public class A179200 extends A158260 {

  private final boolean mImaginary;

  A179200(final boolean imaginary) {
    super(0);
    mImaginary = imaginary;
  }

  /** Construct the sequence. */
  public A179200() {
    this(false);
  }

  @Override
  protected Z term(final int n) {
    // Use the falling factorial of i to form n! * binomial(i, j).
    Z re = Z.ONE;
    Z im = Z.ZERO;
    Z sum = Z.ZERO;
    for (int j = 0; j < n; ++j) {
      final Z scale = Functions.FACTORIAL.z(n).divide(Functions.FACTORIAL.z(j));
      sum = sum.add(get(n, j).multiply(scale).multiply(mImaginary ? im : re));
      final Z t = re.multiply(-j).subtract(im);
      im = re.subtract(im.multiply(j));
      re = t;
    }
    return sum;
  }
}
