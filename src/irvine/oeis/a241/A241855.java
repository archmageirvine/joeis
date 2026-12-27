package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A241855 Array t(n,k) of sum of successive even powers of primes, where t(n,k) = sum_(j=0..k-1) prime(n)^(2j), with n&gt;=1 and k&gt;=0, read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A241855 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A241855() {
    super(1, 1, 0, 1, (n, k) -> {
      final Q value = new Q(Functions.PRIME.z(n).square().pow(k).subtract(1), Functions.PRIME.z(n).square().subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
