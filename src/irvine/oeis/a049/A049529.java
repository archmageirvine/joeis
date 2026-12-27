package irvine.oeis.a049;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A049529 Numbers k such that sum of factorials of digits of k equals pi(k) (A000720).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A049529 extends FiniteSequence {

  /** Construct the sequence. */
  public A049529() {
    super(1, FINITE, new Z[0]);
    // For d >= 9 digits, pi(10^(d-1)) > 10^(d-1)/log(10^(d-1)) > d * 9!.
    final int[] fact = new int[10];
    for (int k = 0; k < fact.length; ++k) {
      fact[k] = Functions.FACTORIAL.i(k);
    }
    final SegmentedPrimeIterator primes = new SegmentedPrimeIterator();
    long p = primes.nextPrime();
    int pi = 0;
    for (int n = 1; pi <= 8 * fact[9]; ++n) {
      if (n == p) {
        ++pi;
        p = primes.nextPrime();
      }
      int sum = 0;
      for (int k = n; k != 0 && sum <= pi; k /= 10) {
        sum += fact[k % 10];
      }
      if (sum == pi) {
        add(Z.valueOf(n));
      }
    }
  }
}
