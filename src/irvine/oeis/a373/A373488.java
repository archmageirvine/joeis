package irvine.oeis.a373;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a018.A018252;

/**
 * A373488 Nonprime natural numbers k such that A276085(k) is a multiple of A003415(k), where A003415 is the arithmetic derivative and A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A373488 extends FilterSequence {

  private static final Fast PRIME = new Fast();

  private static boolean accepts(final Z n) {
    if (n.isOne()) {
      return true;
    }
    final Z d = Functions.ARD.z(n);
    final FactorSequence fs = Jaguar.factor(n);
    if (d.bitLength() <= 31 && n.bitLength() <= 31) {
      final long mod = d.longValue();
      long sum = 0;
      long weight = 1;
      long q = 2;
      for (final Z p : fs.toZArray()) {
        final long limit = p.longValue();
        while (q < limit) {
          if (mod % q == 0 && sum % q != 0) {
            return false;
          }
          weight = weight * q % mod;
          q = PRIME.nextPrime(q);
        }
        sum = (sum + weight * fs.getExponent(p)) % mod;
      }
      return sum == 0;
    }
    Z sum = Z.ZERO;
    Z weight = Z.ONE;
    Z q = Z.TWO;
    for (final Z p : fs.toZArray()) {
      while (q.compareTo(p) < 0) {
        weight = weight.multiply(q).mod(d);
        // All remaining weights are multiples of q.
        if (d.mod(q).isZero() && !sum.mod(q).isZero()) {
          return false;
        }
        q = PRIME.nextPrime(q);
      }
      sum = sum.add(weight.multiply(fs.getExponent(p))).mod(d);
    }
    return sum.isZero();
  }

  /** Construct the sequence. */
  public A373488() {
    super(1, new A018252(), A373488::accepts);
  }
}
