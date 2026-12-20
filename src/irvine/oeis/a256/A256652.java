package irvine.oeis.a256;

import java.util.HashSet;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A256652 Numbers D such that D^2 = A^4 + B^5 + C^6 has more than one solution in positive integers (A, B, C).
 * @author Georg Fischer
 */
public class A256652 extends Sequence1 {

  private final TreeSet<Long> mTerms = new TreeSet<>();
  private long mLimit = 0;

  private void search(final long lo, final long hi) {
    final HashSet<Long> seen = new HashSet<>();
    for (long c = 1; ; ++c) {
      final long c6 = c * c * c * c * c * c;
      if (c6 >= hi) {
        return;
      }
      for (long b = 1; ; ++b) {
        final long sum = c6 + b * b * b * b * b;
        if (sum >= hi) {
          break;
        }
        for (long a = 1; ; ++a) {
          final long t = sum + a * a * a * a;
          if (t > hi) {
            break;
          }
          if (t > lo) {
            final long d = (long) Math.sqrt(t);
            if (d * d == t && !seen.add(d)) {
              mTerms.add(d);
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mTerms.isEmpty()) {
      final long hi = mLimit == 0 ? 1L << 20 : Math.multiplyExact(mLimit, 4);
      search(mLimit, hi);
      mLimit = hi;
    }
    return Z.valueOf(mTerms.pollFirst());
  }
}
