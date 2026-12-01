package irvine.oeis.a402;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402518 Sprague-Grundy value of a single heap of size n in the game where a move splits a heap into two unequal positive heaps whose sizes are not currently present.
 * @author Sean A. Irvine
 */
public class A402518 extends Sequence1 {

  // After Alper Ferudun

  private int mH = 0;
  private final Map<Position, Integer> mCache = new HashMap<>();

  private static final class Position {
    private final int[] mHeaps;
    private final int mHash;

    private Position(final int[] heaps) {
      mHeaps = heaps;
      mHash = Arrays.hashCode(heaps);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof Position && Arrays.equals(mHeaps, ((Position) obj).mHeaps);
    }
  }

  private int sg(final Position p) {
    final Integer cached = mCache.get(p);
    if (cached != null) {
      return cached;
    }

    final Set<Integer> values = new HashSet<>();
    final int[] heaps = p.mHeaps;
    for (int h = 0; h < heaps.length; ++h) {
      final int k = heaps[h];
      for (int i = 1; i < (k + 1) / 2; ++i) {
        final int j = k - i;
        if (Arrays.binarySearch(heaps, i) < 0 && Arrays.binarySearch(heaps, j) < 0) {
          final int[] next = new int[heaps.length + 1];
          System.arraycopy(heaps, 0, next, 0, h);
          System.arraycopy(heaps, h + 1, next, h, heaps.length - h - 1);
          next[heaps.length - 1] = i;
          next[heaps.length] = j;
          Arrays.sort(next);
          values.add(sg(new Position(next)));
        }
      }
    }
    int mex = 0;
    while (values.contains(mex)) {
      ++mex;
    }
    mCache.put(p, mex);
    return mex;
  }

  @Override
  public Z next() {
    ++mH;
    mCache.clear();
    return Z.valueOf(sg(new Position(new int[] {mH})));
  }
}
