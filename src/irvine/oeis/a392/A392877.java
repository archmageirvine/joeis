package irvine.oeis.a392;

import java.util.Map;
import java.util.TreeMap;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392877 a(n) = A276076(A276075(n)), where A276075 and A276076 are factorial base log and exp-functions.
 * @author Gregory Morse
 */
public class A392877 extends LambdaSequence {

  /** Construct the sequence. */
  public A392877() {
    super(1, A392877::normalize);
  }

  private static Z normalize(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final TreeMap<Z, Long> pending = new TreeMap<>();
    for (final Z p : fs.toZArray()) {
      pending.put(p, (long) fs.getExponent(p));
    }
    final Fast prime = new Fast();
    Z result = Z.ONE;
    while (!pending.isEmpty()) {
      final Map.Entry<Z, Long> entry = pending.pollFirstEntry();
      final Z p = entry.getKey();
      final long e = entry.getValue();
      if (p.compareTo(Functions.PRIME.z(e)) >= 0) {
        result = result.multiply(p.pow(e));
      } else {
        final long radix = Functions.PRIME_PI.z(p).longValueExact() + 1;
        result = result.multiply(p.pow(e % radix));
        pending.merge(prime.nextPrime(p), e / radix, Long::sum);
      }
    }
    return result;
  }
}
