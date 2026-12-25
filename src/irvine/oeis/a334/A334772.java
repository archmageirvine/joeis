package irvine.oeis.a334;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A334772 Array read by antidiagonals: T(n,k) is the number of permutations of k indistinguishable copies of 1..n arranged in a circle with exactly 2 local maxima.
 * @author Gregory Morse
 */
public class A334772 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A334772() {
    super(2, 2, 2, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final Z kp5 = Z.valueOf(k).add(5);
    final Z poly = Z.valueOf(k).multiply(k + 4L).add(1);
    final Z b = Binomial.binomial(k + 3L, 3);
    return poly.square().multiply(b.pow(n - 2))
      .add(Z.valueOf(k + 1L).pow(n - 2).multiply(Z.valueOf(k + 2L).multiply(12).subtract(kp5.multiply(k).multiply(n).multiply(6))))
      .multiply(n).multiply(k).divide(kp5.square().multiply2());
  }
}
