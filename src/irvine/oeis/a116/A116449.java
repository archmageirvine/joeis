package irvine.oeis.a116;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A116449 Number of partitions of n into an equal number of prime and composite parts.
 * @author Gregory Morse
 */
public class A116449 extends Sequence0 {

  private final int mFirst;
  private int mN = -1;
  private Z[] mCounts = new Z[0];

  protected A116449(final int first) {
    mFirst = first;
  }

  /** Construct the sequence. */
  public A116449() {
    this(2);
  }

  private void build(final int limit) {
    final Z[][] ways = new Z[limit + 1][2 * limit + 1];
    ways[0][limit] = Z.ONE;
    // Process large parts first, keeping the excess of primes over nonprimes.
    for (int p = limit; p >= mFirst; --p) {
      final int step = Predicates.PRIME.is(p) ? 1 : -1;
      for (int n = p; n <= limit; ++n) {
        final int bound = (n - p) / p;
        for (int d = -bound; d <= bound; ++d) {
          final Z add = ways[n - p][limit + d];
          if (add != null) {
            final int k = limit + d + step;
            ways[n][k] = ways[n][k] == null ? add : ways[n][k].add(add);
          }
        }
      }
    }
    mCounts = new Z[limit + 1];
    for (int n = 0; n <= limit; ++n) {
      mCounts[n] = ways[n][limit] == null ? Z.ZERO : ways[n][limit];
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      build(2 * mN);
    }
    return mCounts[mN];
  }
}
