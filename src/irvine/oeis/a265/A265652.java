package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A265652 Triangle read by rows: T(n,k) is the sum of the union of the divisors of n and k.
 * @author Gregory Morse
 */
public class A265652 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A265652() {
    super(1, 1, 1, (n, k) -> Functions.SIGMA1.z(Z.valueOf(n)).add(Functions.SIGMA1.z(Z.valueOf(k))).subtract(Functions.SIGMA1.z(Functions.GCD.z(Z.valueOf(n), Z.valueOf(k)))));
  }
}
