package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A127170 Triangle read by rows: T(n,k) is the number of divisors of n that are divisible by k, with 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A127170 extends Triangle {

  /** Construct the sequence. */
  public A127170() {
    super(1);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (n + 1L) % (k + 1L) == 0 ? Functions.SIGMA0.z((n + 1L) / (k + 1L)) : Z.ZERO;
  }
}
