package irvine.oeis.a129;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006577;
import irvine.oeis.a006.A006667;
import irvine.util.Pair;

/**
 * A129304 Numbers whose Collatz trajectory does not have the same number of halving steps and the same number of tripling steps as that of any smaller number.
 * @author Gregory Morse
 */
public class A129304 extends Sequence1 {

  private final Set<Pair<Long, Long>> mSeen = new HashSet<>();
  private long mN;

  @Override
  public Z next() {
    while (true) {
      long x = ++mN;
      long h = 0;
      long t = 0;
      while (x > 1) {
        final int shift = Long.numberOfTrailingZeros(x);
        h += shift;
        x >>= shift;
        if (x > (Long.MAX_VALUE - 1) / 3) {
          // Continue in arbitrary precision when the next tripling would overflow.
          final long triples = new A006667().a(x).longValueExact();
          h += new A006577().a(x).longValueExact() - triples;
          t += triples;
          break;
        }
        if (x > 1) {
          x = 3 * x + 1;
          ++t;
        }
      }
      if (mSeen.add(new Pair<>(h, t))) {
        return Z.valueOf(mN);
      }
    }
  }
}
