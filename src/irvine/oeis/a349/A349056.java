package irvine.oeis.a349;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A349056 Number of weakly alternating permutations of the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A349056 extends CachedSequence {

  /** Construct the sequence. */
  public A349056() {
    super(1);
  }

  private static Z count(final int[] multiplicities, final int previous, final boolean increasing, final int left) {
    if (left == 0) {
      return Z.ONE;
    }
    Z result = Z.ZERO;
    final int from = increasing ? previous : 0;
    final int to = increasing ? multiplicities.length - 1 : previous;
    for (int j = from; j <= to; ++j) {
      if (multiplicities[j] > 0) {
        --multiplicities[j];
        result = result.add(count(multiplicities, j, !increasing, left - 1));
        ++multiplicities[j];
      }
    }
    return result;
  }

  @Override
  protected Z compute(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    if (primes.length <= 1) {
      return Z.ONE;
    }
    final int[] multiplicities = new int[primes.length];
    int total = 0;
    for (int j = 0; j < primes.length; ++j) {
      multiplicities[j] = fs.getExponent(primes[j]);
      total += multiplicities[j];
    }
    return count(multiplicities, 0, true, total)
      .add(count(multiplicities, primes.length - 1, false, total));
  }
}
