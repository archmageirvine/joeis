package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A110552 A triangular array related to A077028 and distributing the values of A007582.
 * @author Gregory Morse
 */
public class A110552 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A110552() {
    super(1, 1, 1, (n, k) -> n == 1 ? Z.ONE
      : Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k).subtract(1)).add(Z.TWO.pow(Z.valueOf(n)
        .subtract(1)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(2), Z.valueOf(k).subtract(2)))));
  }
}
