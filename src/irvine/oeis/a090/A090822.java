package irvine.oeis.a090;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090822 Gijswijt's sequence: a(1) = 1; for n&gt;1, a(n) = largest integer k such that the word a(1)a(2)...a(n-1) is of the form xy^k for words x and y (where y has positive length), i.e., the maximum number of repeating blocks at the end of the sequence so far.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A090822 extends Sequence1 {

  private static final int WINDOW = Long.SIZE / 4;
  private final Map<Long, List<Integer>> mEnds = new HashMap<>();
  private int[] mA = new int[64];
  private int mN = 0;
  private long mKey = 0;

  private int repeatCount(final int period) {
    int a = mN - 1;
    int b = a - period;
    while (b >= 0 && mA[a] == mA[b]) {
      --a;
      --b;
    }
    return 1 + (mN - 1 - a) / period;
  }

  private int curlingNumber() {
    int best = 1;
    for (int period = 1; period < WINDOW && period <= mN / (best + 1); ++period) {
      best = Math.max(best, repeatCount(period));
    }
    if (WINDOW <= mN / (best + 1)) {
      // A repeated block with period at least WINDOW must end with
      // identical windows. The packed low bits only reject candidates;
      // repeatCount still compares the original terms exactly.
      final List<Integer> ends = mEnds.get(mKey);
      for (int i = ends.size() - 2; i >= 0; --i) {
        final int period = mN - ends.get(i);
        if (period > mN / (best + 1)) {
          break;
        }
        if (period >= WINDOW) {
          best = Math.max(best, repeatCount(period));
        }
      }
    }
    return best;
  }

  @Override
  public Z next() {
    final int value = curlingNumber();
    if (mN == mA.length) {
      mA = Arrays.copyOf(mA, mN * 2);
    }
    mA[mN++] = value;
    mKey = (mKey << 4) | (value & 15);
    if (mN >= WINDOW) {
      mEnds.computeIfAbsent(mKey, k -> new ArrayList<>()).add(mN);
    }
    return Z.valueOf(value);
  }
}
