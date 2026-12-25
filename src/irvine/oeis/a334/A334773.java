package irvine.oeis.a334;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A334773 Array read by antidiagonals: T(n,k) is the number of permutations of k indistinguishable copies of 1..n with exactly 2 local maxima.
 * @author Gregory Morse
 */
public class A334773 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A334773() {
    super(2, 2, 2, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Z kp5 = Z.valueOf(k).add(5);
    final Z poly = Z.valueOf(k).multiply(k + 4L).add(1);
    final Z b = Binomial.binomial(k + 3L, 3);
    return poly.multiply(b.pow(n - 1))
      .subtract(Z.valueOf(k + 1L).pow(n - 1).multiply(poly.add(Z.valueOf(k).multiply(k + 5L)).add(kp5.multiply(k).multiply(n - 2))))
      .multiply(3).divide(kp5.square());
  }
}
