package irvine.oeis.a137;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137601 a(n) is the smallest number m such that pi(m)+sigma(m)=n*m.
 * @author Georg Fischer
 */
public class A137601 extends LambdaSequence {

  private static final int BLOCK = 1 << 15;

  /** Construct the sequence. */
  public A137601() {
    super(1, n -> {
      final SegmentedMultiplicativeSieve sieve = SegmentedMultiplicativeSieve.sigma(BLOCK);
      long pi = 0;
      for (long start = 1; ; start += BLOCK) {
        sieve.sieve(start, 1);
        for (int j = 0; j < BLOCK; ++j) {
          final long m = start + j;
          final long s = sieve.value(j);
          if (s == m + 1) {
            ++pi;
          }
          if (Math.addExact(s, pi) == Math.multiplyExact(m, n)) {
            return Z.valueOf(m);
          }
        }
      }
    });
  }
}
