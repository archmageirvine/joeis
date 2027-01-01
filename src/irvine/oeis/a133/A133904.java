package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A133904 a(n) = gcd(a(n-1),n-1)*a(n-1) + d(n-1) if a(n-1) is not divisible by 2, otherwise a(n) = a(n-1)/2, where gcd denotes common divisor, d(n) is number of divisors of n.
 * @author Gregory Morse
 */
public class A133904 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A133904() {
    super(1, new long[] {1}, (n, earlier) -> {
      final Z a = earlier.apply(n - 1);
      return a.isOdd() ? a.multiply(a.gcd(Z.valueOf(n - 1))).add(Functions.SIGMA0.z(n - 1)) : a.divide2();
    });
  }
}
