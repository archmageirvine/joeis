package irvine.oeis.a159;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A159459 Rectangular array read by antidiagonals: a(n,m) = number of divisors of m that don't divide n.
 * @author Gregory Morse
 */
public class A159459 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A159459() {
    super(1, 1, 1, 1, (n, m) -> Functions.SIGMA0.z(m).subtract(Functions.SIGMA0.z(Functions.GCD.z(Z.valueOf(n), Z.valueOf(m)))));
  }
}
