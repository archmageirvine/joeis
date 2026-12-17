package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.SignedWindowSum.Score;

/**
 * Count signed-window words by joining two shorter words at their common boundary.
 * @author Gregory Morse
 */
public class SignedWindowJoin extends Sequence1 {

  private final int mLength;
  private int mWindows;
  private final Score mScore;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param length number of windows
   * @param score score of a window
   */
  public SignedWindowJoin(final int length, final Score score) {
    mLength = length;
    mScore = score;
  }

  // Distinct absolute values of signed sums, in increasing order.
  private static final class Sums {
    private final int[] mValues;

    private Sums(final int[] values) {
      mValues = values;
    }

    private Sums extend(final int w) {
      if (w == 0) {
        return this;
      }
      final int[] values = new int[2 * mValues.length];
      int i = 0;
      for (final int v : mValues) {
        values[i++] = Math.abs(v - w);
        values[i++] = Math.addExact(v, w);
      }
      Arrays.sort(values);
      int size = 1;
      for (int j = 1; j < values.length; ++j) {
        if (values[j] != values[size - 1]) {
          values[size++] = values[j];
        }
      }
      return new Sums(size == values.length ? values : Arrays.copyOf(values, size));
    }

    @Override
    public boolean equals(final Object obj) {
      return obj instanceof Sums && Arrays.equals(mValues, ((Sums) obj).mValues);
    }

    @Override
    public int hashCode() {
      return Arrays.hashCode(mValues);
    }
  }

  private static final Sums EMPTY = new Sums(new int[] {0});

  private static final class Bucket {
    private final Z mCount;
    private Sums mSeen;

    private Bucket(final Z count) {
      mCount = count;
    }
  }

  private static Z join(final Map<Sums, Z> left, final Map<Sums, Z> right) {
    final Map<Integer, List<Bucket>> index = new HashMap<>();
    for (final Map.Entry<Sums, Z> e : left.entrySet()) {
      final Bucket bucket = new Bucket(e.getValue());
      for (final int v : e.getKey().mValues) {
        index.computeIfAbsent(v, k -> new ArrayList<>()).add(bucket);
      }
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Sums, Z> e : right.entrySet()) {
      Z count = Z.ZERO;
      for (final int v : e.getKey().mValues) {
        final List<Bucket> matches = index.get(v);
        if (matches != null) {
          for (final Bucket b : matches) {
            // Several common sums still give just one compatible pair of words.
            if (b.mSeen != e.getKey()) {
              b.mSeen = e.getKey();
              count = count.add(b.mCount);
            }
          }
        }
      }
      total = total.add(count.multiply(e.getValue()));
    }
    return total;
  }

  private final Map<Long, Map<Sums, Z>> mCache = new HashMap<>();

  private Map<Sums, Z> half(final int n, final int a, final int b) {
    final long key = ((long) n * (mN + 1) + a) * (mN + 1) + b;
    final Map<Sums, Z> old = mCache.get(key);
    if (old != null) {
      return old;
    }
    final Map<Sums, Z> res = new HashMap<>();
    if (n == 0) {
      res.put(EMPTY, Z.ONE);
    } else {
      for (int c = 0; c <= mN; ++c) {
        final int w = mScore.weight(a, b, c);
        for (final Map.Entry<Sums, Z> e : half(n - 1, mScore.triple() ? b : 0, c).entrySet()) {
          res.merge(e.getKey().extend(w), e.getValue(), Z::add);
        }
      }
    }
    if (n <= (mWindows - 1) / 2) {
      mCache.put(key, res);
    }
    return res;
  }

  @Override
  public Z next() {
    return count(mLength, mN + 1);
  }

  Z count(final int windows, final int largest) {
    mN = largest;
    mWindows = windows;
    mCache.clear();
    Z total = Z.ZERO;
    final int mid = windows / 2;
    // All scores are invariant under reversal. The overlap consists of one or two letters.
    for (int b = 0; b <= mN; ++b) {
      for (int a = 0; a <= (mScore.triple() ? mN : 0); ++a) {
        final Map<Sums, Z> left = half(mid, a, b);
        final Map<Sums, Z> right = mScore.triple() ? half(windows - mid, b, a) : half(windows - mid, 0, b);
        total = total.add(join(left, right));
      }
    }
    mCache.clear();
    return total;
  }
}
