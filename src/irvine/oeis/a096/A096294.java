package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A096294 Triangle T(n,k) read by rows: for n &gt;=0 and n &gt;= k &gt;=0, the fraction of positive integers with exactly k of the first n primes as divisors is T(n,k)/A002110(n).
 * @author Gregory Morse
 */
public class A096294 extends Triangle {

  /** Construct the sequence. */
  public A096294() {
    super(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return n == 0 ? Z.ONE : (k > 0 ? get(n - 1, k - 1) : Z.ZERO).add(k < n ? get(n - 1, k).multiply(Functions.PRIME.z(n).subtract(1)) : Z.ZERO);
  }
}
