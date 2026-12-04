package irvine.oeis.a330;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000123;

/**
 * A330690 Number of ways to factor A108951(n) into "Fermi-Dirac primes" (A050376), where A108951 is fully multiplicative with a(prime(k)) = k-th primorial.
 * @author Gregory Morse
 */
public class A330690 extends Sequence1 {

  private final DirectSequence mBinaryPartitions = DirectSequence.create(new A000123());
  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    long exponent = fs.bigOmega();
    long previousRank = 0;
    Z result = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final long rank = Functions.PRIME_PI.z(p).longValueExact();
      result = result.multiply(mBinaryPartitions.a(exponent / 2).pow(rank - previousRank));
      previousRank = rank;
      exponent -= fs.getExponent(p);
    }
    return result;
  }
}
