package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A134866 Table read by antidiagonals: T(n,k) = sigma(gcd(n,k)).
 * @author Gregory Morse
 */
public class A134866 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A134866() {
    super(1, 1, 1, 1, (n, k) -> Functions.SIGMA1.z(Functions.GCD.z(Z.valueOf(n), Z.valueOf(k))));
  }
}
