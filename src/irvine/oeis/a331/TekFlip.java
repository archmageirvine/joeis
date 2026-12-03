package irvine.oeis.a331;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Exponent coordinates of Tek's flip (A225546).
 * @author Gregory Morse
 */
final class TekFlip {

  private TekFlip() { }

  // The ith row is the binary expansion of the exponent of prime(i+1).
  // Transposing the bits gives the exponents in the image.
  private static List<Z> exponents(final FactorSequence factors) {
    final List<Z> res = new ArrayList<>();
    for (final Z p : factors.toZArray()) {
      final int row = Functions.PRIME_PI.i(p) - 1;
      int e = factors.getExponent(p);
      for (int col = 0; e != 0; ++col, e >>>= 1) {
        if (col == res.size()) {
          res.add(Z.ZERO);
        }
        if ((e & 1) != 0) {
          res.set(col, res.get(col).setBit(row));
        }
      }
    }
    return res;
  }

  static Z divisorCount(final Z n) {
    Z res = Z.ONE;
    for (final Z e : exponents(Jaguar.factor(n))) {
      res = res.multiply(e.add(1));
    }
    return res;
  }

  static Z minimum(final Z n) {
    final FactorSequence factors = Jaguar.factor(n);
    final int width = n.bitLength();
    // A row at or above this bit index yields a prime power exceeding n.
    final int limit = Integer.SIZE - Integer.numberOfLeadingZeros(width - 1);
    if (factors.omega() != 0 && factors.largestPrimeFactor().compareTo(Functions.PRIME.z(limit)) > 0) {
      return n;
    }
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z res = Z.ONE;
    for (final Z e : exponents(factors)) {
      res = res.multiply(p.pow(e));
      if (res.compareTo(n) >= 0) {
        return n;
      }
      p = prime.nextPrime(p);
    }
    return res;
  }

  static Z gcdQuotient(final Z n) {
    final FactorSequence factors = Jaguar.factor(n);
    final Fast prime = new Fast();
    Z p = Z.TWO;
    Z res = Z.ONE;
    for (final Z exponent : exponents(factors)) {
      final long e = factors.getExponent(p);
      // Collapsing the row positions in a column gives A293442's exponent.
      final long power = exponent.min(e).longValueExact() - Math.min(e, exponent.bitCount());
      res = res.multiply(p.pow(power));
      p = prime.nextPrime(p);
    }
    return res;
  }
}
