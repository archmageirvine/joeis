package irvine.oeis.a344;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a108.A108951;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A344594 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A342920(i) = A342920(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A344594 extends RestrictedGrowthTransformSequence {

  private static final A108951 INFLATION = new A108951();
  private static final Fast PRIMES = new Fast();

  private static Z key(final long n) {
    // The primorial of the largest prime factor makes all digits through that prime zero in A342920.
    final long largest = Functions.GPF.l(n);
    Z value = INFLATION.a(n / largest);
    Z rad = Z.ONE;
    Z sum = Z.ZERO;
    for (Z p = PRIMES.nextPrime(Z.valueOf(largest)); !value.isZero(); p = PRIMES.nextPrime(p)) {
      final Z[] qr = value.divideAndRemainder(p);
      if (!qr[1].isZero()) {
        sum = sum.multiply(p).add(rad.multiply(qr[1]));
        rad = rad.multiply(p);
      }
      value = qr[0];
    }
    return sum;
  }

  /** Construct the sequence. */
  public A344594() {
    super(1, new LambdaSequence(1, A344594::key));
  }
}
