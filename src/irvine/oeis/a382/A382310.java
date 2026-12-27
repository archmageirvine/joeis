package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A382310 Array read by ascending antidiagonals: A(n,m) is the squared distance between the roots of the 2nd degree equations z^2 +- n*z + m = 0 on the complex plane.
 * @author Gregory Morse
 */
public class A382310 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A382310() {
    super(0, 0, 0, 1, (n, k) -> Z.valueOf(n).square().subtract(Z.FOUR.multiply(k)).abs());
  }
}
