package irvine.oeis.a402;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402167 Greedy minimal addition Venn diagram: a(n) is the least integer greater than a(n-1) such that all 2^n regions of the Venn diagram of the n questions "Do one or more elements of the multiset sum to a(k)?", 1 &lt;= k &lt;= n, can be filled by multisets of positive integers.
 * @author Sean A. Irvine
 */
public class A402167 extends Sequence1 {

  private final List<Integer> mA = new ArrayList<>();

  private static final class Region {
    private final List<Integer> mRequired;
    private final List<Integer> mForbidden;
    private final int mSum;

    Region(final List<Integer> required, final List<Integer> forbidden) {
      mRequired = required;
      mForbidden = forbidden;
      int sum = 0;
      for (final int v : required) {
        sum += v;
      }
      mSum = sum;
    }
  }

  private static final class State {
    private final long[] mBits;
    private final int mLast;
    private final int mTot;
    private final int mHash;

    State(final BitSet s, final int last, final int tot) {
      mBits = s.toLongArray();
      mLast = last;
      mTot = tot;
      mHash = (31 * java.util.Arrays.hashCode(mBits) + last) * 31 + tot;
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mLast == other.mLast
        && mTot == other.mTot
        && java.util.Arrays.equals(mBits, other.mBits);
    }
  }


  private static boolean go(final BitSet s, final int last, final int tot,
                            final BitSet need, final BitSet bad,
                            final int maxPart, final int maxSum,
                            final int candidate, final Set<State> seen) {

    final BitSet missing = (BitSet) need.clone();
    missing.andNot(s);
    if (missing.isEmpty()) {
      return true;
    }

    if (!seen.add(new State(s, last, tot))) {
      return false;
    }

    for (int e = last; e <= maxPart && tot + e <= maxSum; ++e) {
      final BitSet t = new BitSet();

      // Shift the reachable sums by e.
      for (int i = s.nextSetBit(0); i >= 0 && i + e <= candidate;
           i = s.nextSetBit(i + 1)) {
        t.set(i + e);
      }

      t.or(s);
      t.set(e);

      // Check that no forbidden sum is reachable.
      if (!t.equals(s) && !t.intersects(bad)
        && go(t, e, tot + e, need, bad, maxPart,
        maxSum, candidate, seen)) {
        return true;
      }
    }
    return false;
  }


  private static boolean fillable(final List<Integer> region, final List<Integer> forbidden, final int candidate) {
    if (region.isEmpty()) {
      return true;
    }
    final BitSet need = new BitSet();
    final BitSet bad = new BitSet();
    int sum = 0;
    int maxPart = 0;

    for (final int r : region) {
      need.set(r);
      sum += r;
      maxPart = Math.max(maxPart, r);
    }

    for (final int f : forbidden) {
      bad.set(f);
    }

    return go(new BitSet(), 1, 0, need, bad, maxPart,
      sum, candidate, new HashSet<>(256));
  }

  private boolean checkRegions(final int pos, final int candidate, final List<Integer> region, final List<Integer> forbidden) {
    if (pos == mA.size()) {
      forbidden.add(candidate);
      final boolean ok = fillable(region, forbidden, candidate);
      forbidden.remove(forbidden.size() - 1);
      return ok;
    }

    final int v = mA.get(pos);

    region.add(v);
    if (!checkRegions(pos + 1, candidate, region, forbidden)) {
      region.remove(region.size() - 1);
      return false;
    }
    region.remove(region.size() - 1);

    forbidden.add(v);
    if (!checkRegions(pos + 1, candidate, region, forbidden)) {
      forbidden.remove(forbidden.size() - 1);
      return false;
    }
    forbidden.remove(forbidden.size() - 1);

    return true;
  }

  private boolean acceptable(final int candidate) {
    return checkRegions(0, candidate, new ArrayList<>(), new ArrayList<>());
  }

  @Override
  public Z next() {
    int c = mA.isEmpty() ? 1 : mA.get(mA.size() - 1) + 1;
    while (!acceptable(c)) {
      ++c;
    }
    mA.add(c);
    return Z.valueOf(c);
  }
}
