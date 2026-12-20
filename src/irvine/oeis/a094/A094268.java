package irvine.oeis.a094;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A094268 Starting term of smallest consecutive n-tuples of abundant numbers.
 * @author Georg Fischer
 */
public class A094268 extends LambdaSequence {

  private static final int BLOCK = 1 << 15;

  /** Construct the sequence. */
  public A094268() {
    super(1, n -> {
      final SegmentedMultiplicativeSieve sieve = SegmentedMultiplicativeSieve.sigma(BLOCK);
      long run = 0;
      for (long start = 1; ; start += BLOCK) {
        sieve.sieve(start, 1);
        for (int j = 0; j < BLOCK; ++j) {
          final long k = start + j;
          run = sieve.value(j) > Math.multiplyExact(2, k) ? run + 1 : 0;
          if (run == n) {
            return Z.valueOf(k - n + 1);
          }
        }
      }
    });
  }
}
