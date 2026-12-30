package irvine.oeis.a327;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.transform.FactorizationStatistic;

/**
 * A327498 Maximum divisor of n whose prime multiplicities are distinct (A130091).
 * @author Gregory Morse
 */
public class A327498 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A327498() {
    super(false, A327498::maximum);
  }

  /**
   * Largest divisor with distinct positive prime multiplicities.
   * @param fs prime factorization
   * @return maximum divisor
   */
  public static Z maximum(final FactorSequence fs) {
    final Z[] primes = fs.toZArray();
    Arrays.sort(primes, Comparator.comparingInt(fs::getExponent).reversed());
    final PriorityQueue<Z> eligible = new PriorityQueue<>(Comparator.reverseOrder());
    Z result = Z.ONE;
    int k = 0;
    // Assign each exponent to the largest eligible prime. Swapping it
    // with a smaller exponent on a larger prime can only increase the product.
    for (int e = primes.length == 0 ? 0 : fs.getExponent(primes[0]); e > 0; --e) {
      while (k < primes.length && fs.getExponent(primes[k]) == e) {
        eligible.add(primes[k++]);
      }
      if (!eligible.isEmpty()) {
        result = result.multiply(eligible.remove().pow(e));
      }
    }
    return result;
  }
}
