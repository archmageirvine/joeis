package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts distinct window sums by grouping the equality partitions of prefix levels.
 * The entering and leaving labels form disjoint pairs when there are at most
 * half as many differences as labels. A block profile counts assignments by
 * the set of labels used, so profiles combine by disjoint-set convolution.
 * All unused labels (bridge endpoints and middle positions) can be ordered freely.
 */
final class DistinctWindowCore {
  private static final long[] FACT = new long[17];
  private static final int HALF_BITS = 8;
  private static final int HALF_MASK = (1 << HALF_BITS) - 1;
  private static final int[][][] SUBMASKS = submasks();
  private static final int[][] CHOOSE = binomials();
  static {
    FACT[0] = 1;
    for (int i = 1; i < FACT.length; ++i) {
      FACT[i] = FACT[i - 1] * i;
    }
  }

  private static final class Table {
    private final int mSize;
    private int[] mMasks = new int[8];
    private long[] mCounts = new long[8];
    private int mLength;
    private int mId;

    Table(final int s) {
      mSize = s;
    }

    private void add(final int mask, final long count) {
      if (mLength == mMasks.length) {
        mMasks = Arrays.copyOf(mMasks, 2 * mLength);
        mCounts = Arrays.copyOf(mCounts, 2 * mLength);
      }
      mMasks[mLength] = mask;
      mCounts[mLength++] = count;
    }
  }

  private static int[][][] submasks() {
    final int[][][] result = new int[HALF_MASK + 1][HALF_BITS + 1][];
    for (int mask = 0; mask <= HALF_MASK; ++mask) {
      final int[] sizes = new int[HALF_BITS + 1];
      int s = mask;
      do {
        ++sizes[Integer.bitCount(s)];
        s = (s - 1) & mask;
      } while (s != mask);
      for (int i = 0; i <= HALF_BITS; ++i) {
        result[mask][i] = new int[sizes[i]];
      }
      Arrays.fill(sizes, 0);
      s = mask;
      do {
        final int cardinality = Integer.bitCount(s);
        result[mask][cardinality][sizes[cardinality]++] = s;
        s = (s - 1) & mask;
      } while (s != mask);
    }
    return result;
  }

  private static int[][] binomials() {
    final int[][] binomials = new int[FACT.length][FACT.length];
    for (int n = 0; n < binomials.length; ++n) {
      binomials[n][0] = 1;
      binomials[n][n] = 1;
      for (int k = 1; k < n; ++k) {
        binomials[n][k] = binomials[n - 1][k - 1] + binomials[n - 1][k];
      }
    }
    return binomials;
  }

  private static final class Key {
    private final int[] mIds;
    private final int mHash;

    Key(final Table[] forms) {
      mIds = new int[forms.length];
      for (int i = 0; i < forms.length; ++i) {
        mIds[i] = forms[i].mId;
      }
      Arrays.sort(mIds);
      mHash = Arrays.hashCode(mIds);
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object other) {
      return other instanceof Key && Arrays.equals(mIds, ((Key) other).mIds);
    }
  }

  private final int mN;
  private final int mAll;
  private final byte[] mBits;
  private final int[] mSums;
  private final int mSpan;
  private final Table[][] mFixed;
  private final long[] mScratch;
  private final long[] mLookup;
  private final int[] mTouched;
  private final int[][] mMasksBySize;
  private final Map<Long, Table> mForms = new HashMap<>();
  private final Map<Key, Table> mProducts = new HashMap<>();
  private final Map<Key, Long> mTotals = new HashMap<>();
  private int mFormCells;
  private int mProductCells;
  private int mNextId;

  private DistinctWindowCore(final int[] values) {
    mN = values.length;
    mAll = (1 << mN) - 1;
    mBits = new byte[mAll + 1];
    mSums = new int[mAll + 1];
    for (int s = 1; s <= mAll; ++s) {
      final int b = s & -s;
      mBits[s] = (byte) (mBits[s ^ b] + 1);
      mSums[s] = mSums[s ^ b] + values[Integer.numberOfTrailingZeros(b)];
    }
    mSpan = mSums[mAll];
    mFixed = new Table[mN + 1][];
    mScratch = new long[mAll + 1];
    mLookup = new long[mAll + 1];
    mTouched = new int[mAll + 1];
    mMasksBySize = new int[mN + 1][];
  }

  private int[] masks(final int size) {
    if (mMasksBySize[size] == null) {
      final int[] masks = new int[CHOOSE[mN][size]];
      for (int mask = 1, k = 0; mask <= mAll; ++mask) {
        if (mBits[mask] == size) {
          masks[k++] = mask;
        }
      }
      mMasksBySize[size] = masks;
    }
    return mMasksBySize[size];
  }

  private Table[] buckets(final int size) {
    if (mFixed[size] == null) {
      final Table[] by = new Table[mSpan + 1];
      final int[] freq = new int[mSpan + 1];
      final int[] keys = new int[mSpan + 1];
      for (int mask = 1; mask <= mAll; ++mask) {
        if (mBits[mask] != size) {
          continue;
        }
        if (size == 2) {
          final int d = mSums[mask ^ (mask & -mask)] - mSums[mask & -mask];
          if (by[d] == null) {
            by[d] = new Table(size);
          }
          by[d].add(mask, 1);
          continue;
        }
        // For a group of c edge differences, choose the c positive labels.
        // The plan accounts for both orders of the c positive and c negative labels.
        int used = 0;
        for (int part = mask; part != 0; part = (part - 1) & mask) {
          if (2 * mBits[part] == size) {
            final int d = 2 * mSums[part] - mSums[mask];
            if (d >= 0 && freq[d]++ == 0) {
              keys[used++] = d;
            }
          }
        }
        for (int j = 0; j < used; ++j) {
          final int d = keys[j];
          if (by[d] == null) {
            by[d] = new Table(size);
          }
          by[d].add(mask, freq[d]);
          freq[d] = 0;
        }
      }
      mFixed[size] = by;
    }
    return mFixed[size];
  }

  private Table combine(final Table x, final Table y) {
    final Table a = x.mLength <= y.mLength ? x : y;
    final Table b = a == x ? y : x;
    int used = 0;
    final int complement = mN - a.mSize;
    final int size = a.mSize + b.mSize;
    final int candidates = CHOOSE[complement][b.mSize];
    // At high occupancy, visit the result masks once after accumulation.
    final long work = (long) a.mLength * b.mLength * candidates;
    final boolean dense = work > 4L * CHOOSE[mN][b.mSize] * CHOOSE[mN][size];
    if (candidates < 2 * b.mLength) {
      for (int j = 0; j < b.mLength; ++j) {
        mLookup[b.mMasks[j]] = b.mCounts[j];
      }
      for (int i = 0; i < a.mLength; ++i) {
        final int mask = a.mMasks[i];
        final int available = mAll ^ mask;
        final int low = available & HALF_MASK;
        final int high = available >>> HALF_BITS;
        // Every mask of b has exactly b.mSize labels. Other submasks have
        // zero lookup weight, so visit only the matching cardinality.
        final int first = Math.max(0, b.mSize - mBits[high]);
        final int last = Math.min(b.mSize, mBits[low]);
        final long weight = a.mCounts[i];
        for (int k = first; k <= last; ++k) {
          for (final int v : SUBMASKS[high][b.mSize - k]) {
            final int shifted = v << HALF_BITS;
            for (final int u : SUBMASKS[low][k]) {
              final int s = shifted | u;
              final long w = mLookup[s];
              if (w != 0) {
                final int union = mask | s;
                if (!dense && mScratch[union] == 0) {
                  mTouched[used++] = union;
                }
                mScratch[union] += weight * w;
              }
            }
          }
        }
      }
      for (int j = 0; j < b.mLength; ++j) {
        mLookup[b.mMasks[j]] = 0;
      }
    } else {
      for (int i = 0; i < a.mLength; ++i) {
        final int mask = a.mMasks[i];
        for (int j = 0; j < b.mLength; ++j) {
          final int other = b.mMasks[j];
          if ((mask & other) == 0) {
            final int u = mask | other;
            if (!dense && mScratch[u] == 0) {
              mTouched[used++] = u;
            }
            mScratch[u] += a.mCounts[i] * b.mCounts[j];
          }
        }
      }
    }
    final Table result = new Table(size);
    if (dense) {
      for (final int mask : masks(size)) {
        if (mScratch[mask] != 0) {
          result.add(mask, mScratch[mask]);
          mScratch[mask] = 0;
        }
      }
    } else {
      for (int k = 0; k < used; ++k) {
        final int mask = mTouched[k];
        result.add(mask, mScratch[mask]);
        mScratch[mask] = 0;
      }
    }
    return result;
  }

  private Table form(final int[] sizes, final int d) {
    if (d > mSpan) {
      return null;
    }
    long key = d;
    for (final int s : sizes) {
      key += 1L << (12 + 4 * (s / 2 - 1));
    }
    final Table hit = mForms.get(key);
    if (hit != null) {
      return hit;
    }
    Table result = null;
    for (final int s : sizes) {
      final Table t = buckets(s)[d];
      if (t == null) {
        return null;
      }
      result = result == null ? t : combine(result, t);
    }
    if (result == null || result.mLength == 0) {
      return null;
    }
    // A one-factor bucket is identified by its size and difference.
    result.mId = ++mNextId;
    if (mFormCells + result.mLength <= 1600000 || sizes.length == 1) {
      mForms.put(key, result);
      mFormCells += result.mLength;
    }
    return result;
  }

  private Table product(final Table[] tables) {
    if (tables.length == 1) {
      return tables[0];
    }
    final Key key = new Key(tables);
    final Table hit = mProducts.get(key);
    if (hit != null) {
      return hit;
    }
    final int mid = tables.length >>> 1;
    final Table a = product(Arrays.copyOfRange(tables, 0, mid));
    final Table b = product(Arrays.copyOfRange(tables, mid, tables.length));
    final Table result = combine(a, b);
    if (mProductCells + result.mLength <= 1600000 && mProducts.size() < 80000) {
      mProducts.put(key, result);
      mProductCells += result.mLength;
    }
    return result;
  }

  private long joinTotal(final Table[] tables) {
    if (tables.length == 1) {
      long result = 0;
      for (int i = 0; i < tables[0].mLength; ++i) {
        result += tables[0].mCounts[i];
      }
      return result;
    }
    final Key key = new Key(tables);
    final Long cached = mTotals.get(key);
    if (cached != null) {
      return cached;
    }
    final List<Table> l = new ArrayList<>();
    final List<Table> r = new ArrayList<>();
    final Table[] sorted = tables.clone();
    Arrays.sort(sorted, Comparator.comparingInt(t -> -t.mLength));
    double wl = 0;
    double wr = 0;
    for (final Table t : sorted) {
      final double log = Math.log(2 + t.mLength);
      if (wl <= wr) {
        l.add(t);
        wl += log;
      } else {
        r.add(t);
        wr += log;
      }
    }
    Table a = product(l.toArray(new Table[0]));
    Table b = product(r.toArray(new Table[0]));
    if (a.mLength > b.mLength) {
      final Table t = a;
      a = b;
      b = t;
    }
    long result = 0;
    if (a.mSize + b.mSize == mN) {
      for (int j = 0; j < b.mLength; ++j) {
        mLookup[b.mMasks[j]] = b.mCounts[j];
      }
      for (int i = 0; i < a.mLength; ++i) {
        result += a.mCounts[i] * mLookup[mAll ^ a.mMasks[i]];
      }
      for (int j = 0; j < b.mLength; ++j) {
        mLookup[b.mMasks[j]] = 0;
      }
    } else {
      final Table combined = combine(a, b);
      for (int k = 0; k < combined.mLength; ++k) {
        result += combined.mCounts[k];
      }
    }
    if (mTotals.size() < 180000) {
      mTotals.put(key, result);
    }
    return result;
  }

  private final class Parameters {
    private final DistinctWindowPlan.Block mBlock;
    private final int[] mValues;
    private final Table[] mForms;
    private final long[] mProfile;
    private long mTotal;

    Parameters(final DistinctWindowPlan.Block b, final boolean profiles) {
      mBlock = b;
      mValues = new int[b.mDomains.length];
      mForms = new Table[b.mSizes.length];
      mProfile = profiles ? new long[mAll + 1] : null;
    }

    void run(final int step, final boolean nonzero) {
      if (step < mValues.length) {
        final Table[] gaps = buckets(mBlock.mDomains[step]);
        for (int d = 0; d < gaps.length; ++d) {
          if (gaps[d] != null) {
            mValues[step] = d;
            run(step + 1, nonzero || d != 0);
            if (nonzero && d != 0) {
              mValues[step] = -d;
              run(step + 1, true);
            }
          }
        }
        return;
      }
      for (int j = 0; j < mForms.length; ++j) {
        int d = 0;
        for (int k = 0; k < mValues.length; ++k) {
          d += mBlock.mVectors[j][k] * mValues[k];
        }
        mForms[j] = form(mBlock.mSizes[j], Math.abs(d));
        if (mForms[j] == null) {
          return;
        }
      }
      final long weight = mBlock.mFactor * (nonzero ? 2 : 1);
      if (mProfile == null) {
        mTotal += weight * joinTotal(mForms);
      } else {
        final Table t = product(mForms);
        for (int j = 0; j < t.mLength; ++j) {
          mProfile[t.mMasks[j]] += weight * t.mCounts[j];
        }
      }
    }

    Table table() {
      final int size = 2 * mBlock.mEdges;
      final Table t = new Table(size);
      for (int s = 1; s <= mAll; ++s) {
        if (mProfile[s] != 0) {
          t.add(s, mProfile[s]);
        }
      }
      t.mId = ++mNextId;
      return t;
    }
  }

  private long evaluate(final DistinctWindowPlan.Block[] definitions, final int[][] cases) {
    final long[] values = new long[definitions.length];
    final boolean[] computed = new boolean[values.length];
    final Table[] profiles = new Table[definitions.length];
    long total = 0;
    for (final int[] c : cases) {
      final long count;
      if (c.length == 1) {
        count = FACT[mN];
      } else if (c.length == 2) {
        final int k = c[1];
        if (!computed[k]) {
          final Parameters p = new Parameters(definitions[k], false);
          p.run(0, false);
          values[k] = p.mTotal * FACT[mN - 2 * definitions[k].mEdges];
          computed[k] = true;
        }
        count = values[k];
      } else {
        final Table[] tables = new Table[c.length - 1];
        int used = 0;
        for (int i = 1; i < c.length; ++i) {
          final int k = c[i];
          if (profiles[k] == null) {
            final Parameters p = new Parameters(definitions[k], true);
            p.run(0, false);
            profiles[k] = p.table();
          }
          tables[i - 1] = profiles[k];
          used += profiles[k].mSize;
        }
        count = joinTotal(tables) * FACT[mN - used];
      }
      total += c[0] * count;
    }
    return total;
  }

  static Z count(final int[] values, final int pairs) {
    final DistinctWindowPlan plan = DistinctWindowPlan.of(pairs);
    return Z.valueOf(new DistinctWindowCore(values).evaluate(plan.mBlocks, plan.mCases));
  }

  static long factorial(final int n) {
    return FACT[n];
  }
}
