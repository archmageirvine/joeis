package irvine.oeis.a238;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a025.A025487;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A238746 Number of distinct prime signatures that occur among the divisors of the n-th prime signature number (A025487(n)).
 * @author Gregory Morse
 */
public class A238746 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A238746() {
    super(1, new A025487(), A238746::countPartitions);
  }

  private static Z countPartitions(final Z k) {
    final FactorSequence fs = Jaguar.factor(k);
    final Z[] primes = fs.toZArray();
    Z[] counts = {Z.ONE};
    // The prime signature of k is weakly decreasing. A divisor signature
    // is possible exactly when its Young diagram fits inside that signature.
    for (int j = primes.length - 1; j >= 0; --j) {
      final Z[] next = new Z[fs.getExponent(primes[j]) + 1];
      Z total = Z.ZERO;
      for (int i = 0; i < next.length; ++i) {
        total = total.add(counts[Math.min(i, counts.length - 1)]);
        next[i] = total;
      }
      counts = next;
    }
    return counts[counts.length - 1];
  }
}
