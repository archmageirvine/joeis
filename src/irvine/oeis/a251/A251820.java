package irvine.oeis.a251;

import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a237.A237270;
import irvine.oeis.a237.A237271;

/**
 * A251820 Numbers k for which the symmetric representation of sigma(k) has at least 3 parts, all having the same area.
 * @author Georg Fischer
 */
public class A251820 extends Sequence1 {

  private final A237271 mCount = new A237271();
  private long mK = 0;

  @Override
  public Z next() {
    while (true) {
      ++mK;
      final Z count = mCount.next();
      if (count.compareTo(Z.THREE) >= 0) {
        final List<Z> parts = A237270.symmetricRepresentationSigma(mK);
        if (Collections.frequency(parts, parts.get(0)) == parts.size()) {
          return Z.valueOf(mK);
        }
      }
    }
  }
}
