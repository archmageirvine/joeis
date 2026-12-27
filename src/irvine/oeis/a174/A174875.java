package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A174875 Triangle read by rows: T(n,k) = sigma(n) mod tau(k), where sigma(.) is the sum of divisors and tau(.) is the number of divisors.
 * @author Gregory Morse
 */
public class A174875 extends Triangle {

  /** Construct the sequence. */
  public A174875() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Functions.SIGMA1.z(n + 1L).mod(Functions.SIGMA0.z(k + 1L));
  }
}
