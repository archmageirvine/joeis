package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403522 Sprague-Grundy value of a Pyranim game starting with a full pyramid on n tiers.
 * @author Sean A. Irvine
 */
public class A403522 extends Sequence0 {

  private final Map<List<Integer>, Integer> mCache = new HashMap<>();
  private int mN = -1;

  private int sg(final List<Integer> r) {
    final Integer cached = mCache.get(r);
    if (cached != null) {
      return cached;
    }

    final int len = r.size();
    if (len == 0) {
      return 0;
    }

    final boolean[] seen = new boolean[len + 1];
    for (int i = 0; i < len; ++i) {
      final int ri = r.get(i);
      for (int j = i + 1; j <= ri; ++j) {
        if (i == 0 || j == ri || r.get(i - 1) < j) {
          final List<Integer> child = new ArrayList<>(r);
          for (int k = 0; k <= i; ++k) {
            child.set(k, Math.min(child.get(k), j - 1));
          }
          final int g = sg(child);
          if (g < seen.length) {
            seen[g] = true;
          }
        }
      }
    }

    int mex = 0;
    while (mex < seen.length && seen[mex]) {
      ++mex;
    }

    mCache.put(new ArrayList<>(r), mex);
    return mex;
  }

  @Override
  public Z next() {
    ++mN;
    final List<Integer> r = new ArrayList<>();
    for (int k = 0; k < mN; ++k) {
      r.add(mN);
    }
    return Z.valueOf(sg(r));
  }
}
