package irvine.oeis.a065;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.RecordSequence;
import irvine.oeis.a001.A001037;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A065426 Incrementally larger terms in the continued fraction (A065645) for the twin prime constant (A005597).
 * @author Gregory Morse
 */
public class A065426 extends RecordSequence {

  // Evaluate the necklace product of A005597 with the primes below
  // 256 removed. Compute all the integer zeta values in one pass.
  private static final class TwinPrimeConstant extends CR {

    @Override
    public Z getApprox(final int precision) {
      // The continued fraction requests 32 extra bits at a time.
      // Grow geometrically to avoid rebuilding all the Euler sums.
      int bits = 48;
      while (bits < -precision) {
        bits = Math.multiplyExact(2, bits);
      }
      return scale(super.getApprox(-bits - 3), -bits - 3 - precision);
    }

    private Z[] zeta(final int bits, final int limit) {
      // Euler transformation of eta(s), as in Zeta.acceleratedZeta.
      final Z[] sum = new Z[limit + 1];
      Arrays.fill(sum, Z.ZERO);
      Z weight = Z.ONE.shiftLeft(bits);
      Z choose = Z.ONE;
      for (int j = 1; j <= bits; ++j) {
        weight = weight.subtract(choose);
        choose = choose.multiply(bits - j + 1).divide(j);
        Z t = weight.divide(j);
        for (int k = 2; k <= limit && !t.isZero(); ++k) {
          t = t.divide(j);
          sum[k] = sum[k].signedAdd((j & 1) != 0, t);
        }
      }
      for (int k = 2; k <= limit; ++k) {
        sum[k] = sum[k].add(sum[k].divide(Z.ONE.shiftLeft(k - 1).subtract(1)));
      }
      return sum;
    }

    @Override
    protected Z approximate(final int precision) {
      // The k-th exponent is at most 2^k/k. Summing over all
      // integers above 256 bounds the omitted log tail by 512/128^limit.
      final int target = Math.max(32, -precision);
      final int limit = (target + 24) / 7 + 1;
      // Guard for the largest exponent and accumulated truncations.
      final int bits = target + limit + 2 * Z.valueOf(target).bitLength() + 24;
      final Z[] z = zeta(bits, limit);
      final Fast primes = new Fast();
      final Z one = Z.ONE.shiftLeft(bits);
      Z result = one;
      for (long p = 2; p < 256; p = primes.nextPrime(p)) {
        if (p > 2) {
          result = result.multiply(p * (p - 2)).divide((p - 1) * (p - 1));
        }
        Z power = Z.valueOf(p);
        for (int k = 2; k <= limit; ++k) {
          power = power.multiply(p);
          z[k] = z[k].subtract(z[k].divide(power));
        }
      }
      final A001037 necklaces = new A001037();
      for (int k = 2; k <= limit; ++k) {
        final Z e = necklaces.a(Z.valueOf(k));
        // Expand (1 + d)^(-e). After removing the small primes,
        // e*d < 1/100, so very few terms are needed for large k.
        final Z d = z[k].subtract(one).max(Z.ZERO);
        Z term = result;
        for (int j = 1; !term.isZero(); ++j) {
          term = term.multiply(d).multiply(e.add(j - 1)).shiftRight(bits).divide(j);
          result = result.signedAdd((j & 1) == 0, term);
        }
      }
      return scale(result, -bits - precision);
    }
  }

  /** Construct the sequence. */
  public A065426() {
    super(1, new CertifiedContinuedFractionSequence(0, new TwinPrimeConstant()));
  }
}
