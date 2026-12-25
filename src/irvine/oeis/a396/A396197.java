package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A396197 Triangle read by rows: T(n, k) = (-1)^k*binomial(n, k) * (2*F(n - k) + F(n - k + 2)) where F(n) are the Fibonacci numbers.
 * @author Gregory Morse
 */
public class A396197 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A396197() {
    super(0, 0, 0, (n, k) -> Z.NEG_ONE.pow(k).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))).multiply(Functions.FIBONACCI.z(Z.valueOf(n).subtract(k)).multiply(2).add(Functions.FIBONACCI.z(Z.valueOf(n).subtract(k).add(2)))));
  }
}
