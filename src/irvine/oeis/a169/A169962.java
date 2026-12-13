package irvine.oeis.a169;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A169962 Number of n-digit primes in carryless arithmetic mod 10.
 * @author Gregory Morse
 */
public class A169962 extends LambdaSequence {

  private static Z count(final long n) {
    if (n < 2) {
      return Z.ZERO;
    }
    final long degree = n - 1;
    Z sum = Z.ZERO;
    // Modulo 10 split into GF(2) and GF(5). One component is
    // irreducible and the other is a unit; there are four choices
    // of leading coefficient times unit for either type.
    for (final Z d : Jaguar.factor(degree).divisors()) {
      final long k = d.longValueExact();
      sum = sum.add(Z.ONE.shiftLeft(k).add(Z.FIVE.pow(k)).multiply(Functions.MOBIUS.i(degree / k)));
    }
    return sum.multiply(4).divide(degree);
  }

  /** Construct the sequence. */
  public A169962() {
    super(0, A169962::count);
  }
}
