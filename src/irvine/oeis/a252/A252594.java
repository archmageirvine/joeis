package irvine.oeis.a252;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.RecordPositionSequence;

/**
 * A252594 Numbers m such that the number of integers x with 1 &lt;= x &lt; m and x^m == 1 (mod m) is greater than for every smaller positive integer m.
 * @author Gregory Morse
 */
public class A252594 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A252594() {
    super(1, new LambdaSequence(1, A252594::roots), 1, false);
  }

  private static Z roots(final long n) {
    if (n == 1) {
      // The record sequence counts 1 <= x < n, rather than 1 <= x <= n.
      return Z.ZERO;
    }
    // Use the unit groups modulo the prime powers of n and the CRT.
    // For odd p^e, gcd(n, phi(p^e)) = p^(e-1)*gcd(n, p-1).
    // For p = 2 every unit is a solution, contributing 2^(e-1).
    final Z modulus = Z.valueOf(n);
    Z count = modulus;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      count = count.divide(p).multiply(modulus.gcd(p.subtract(1)));
    }
    return count;
  }
}
