package irvine.oeis.a007;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A007760 Number of bounded solid partitions (x_i,j,k) with 0 &lt;= x_i,j,k &lt;= n and 0 &lt;= i,j,k &lt;= n.
 * @author Sean A. Irvine
 */
public class A007760 extends Sequence0 {

  private int mN = -1;

  // Compact immutable bit-packed plane partition (4 bits per cell)
  private static final class PackedState {
    private final long[] mWords;
    private final int mHash;

    PackedState(final long[] words) {
      mWords = words;
      mHash = Arrays.hashCode(words);
    }

    int get(final int idx) {
      return (int) ((mWords[idx >>> 4] >>> ((idx & 15) << 2)) & 0xFL);
    }

    PackedState increment(final int idx) {
      final long[] next = mWords.clone();
      next[idx >>> 4] += 1L << ((idx & 15) << 2);
      return new PackedState(next);
    }

    PackedState complement(final int n, final int numVars) {
      final long[] comp = new long[mWords.length];
      for (int i = 0; i < numVars; ++i) {
        final long compVal = n - get(i);
        final int target = numVars - 1 - i;
        comp[target >>> 4] |= compVal << ((target & 15) << 2);
      }
      return new PackedState(comp);
    }

    @Override
    public boolean equals(final Object o) {
      if (this == o) {
        return true;
      }
      if (!(o instanceof PackedState)) {
        return false;
      }
      return Arrays.equals(mWords, ((PackedState) o).mWords);
    }

    @Override
    public int hashCode() {
      return mHash;
    }
  }

  // Compact sparse representation of (lastMoveIdx, descents) -> count
  private static final class SparseDp {
    int[] mKeys; // packed: (lastMoveIdx << 16) | descents
    Z[] mVals;
    int mSize;

    SparseDp(final int cap) {
      mKeys = new int[cap];
      mVals = new Z[cap];
    }

    void add(final int key, final Z val) {
      for (int i = 0; i < mSize; ++i) {
        if (mKeys[i] == key) {
          mVals[i] = mVals[i].add(val);
          return;
        }
      }
      if (mSize == mKeys.length) {
        final int newCap = mKeys.length * 2;
        mKeys = Arrays.copyOf(mKeys, newCap);
        mVals = Arrays.copyOf(mVals, newCap);
      }
      mKeys[mSize] = key;
      mVals[mSize] = val;
      ++mSize;
    }
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN == 1) {
      return Z.TWO;
    }
    if (mN > 15) {
      throw new UnsupportedOperationException("4-bit packing supports n <= 15");
    }

    final int kDim = mN * mN * mN;
    final int maxDescents = kDim - 3 * mN + 2; // Eq. (5.11)
    final int halfM = maxDescents / 2;
    final int numVars = mN * mN;
    final int numWords = (numVars + 15) >>> 4;
    final int midWeight = kDim / 2;

    Map<PackedState, SparseDp> currentLayer = new HashMap<>();
    final SparseDp initDp = new SparseDp(1);
    initDp.add(0, Z.ONE);
    currentLayer.put(new PackedState(new long[numWords]), initDp);

    // Traverse up to midWeight = floor(n^3 / 2)
    for (int w = 0; w < midWeight; ++w) {
      final Map<PackedState, SparseDp> nextLayer = new HashMap<>(currentLayer.size() * 2);
      for (final Map.Entry<PackedState, SparseDp> entry : currentLayer.entrySet()) {
        final PackedState state = entry.getKey();
        final SparseDp dp = entry.getValue();
        for (int r = 0; r < mN; ++r) {
          for (int c = 0; c < mN; ++c) {
            final int idx = r * mN + c;
            final int val = state.get(idx);
            if (val < mN) {
              final int upVal = r == 0 ? mN : state.get(idx - mN);
              final int leftVal = c == 0 ? mN : state.get(idx - 1);
              if (upVal > val && leftVal > val) {
                final PackedState nextState = state.increment(idx);
                SparseDp nextDp = nextLayer.get(nextState);
                if (nextDp == null) {
                  nextDp = new SparseDp(4);
                  nextLayer.put(nextState, nextDp);
                }
                for (int i = 0; i < dp.mSize; ++i) {
                  final int key = dp.mKeys[i];
                  final int prevIdx = key >>> 16;
                  final int d = key & 0xFFFF;
                  final int nextD = d + (prevIdx > idx ? 1 : 0);
                  if (nextD <= halfM) {
                    nextDp.add((idx << 16) | nextD, dp.mVals[i]);
                  }
                }
              }
            }
          }
        }
      }
      currentLayer = nextLayer;
    }
    // Meet-in-the-middle combination at midWeight
    final Z[] a = new Z[maxDescents + 1];
    Arrays.fill(a, Z.ZERO);
    if ((kDim & 1) == 0) {
      for (final Map.Entry<PackedState, SparseDp> entry : currentLayer.entrySet()) {
        final PackedState state = entry.getKey();
        final PackedState comp = state.complement(mN, numVars);
        final SparseDp dp1 = entry.getValue();
        final SparseDp dp2 = currentLayer.get(comp);
        if (dp2 == null) {
          continue;
        }
        for (int i = 0; i < dp1.mSize; ++i) {
          final int k1 = dp1.mKeys[i];
          final int last1 = k1 >>> 16;
          final int d1 = k1 & 0xFFFF;
          final Z v1 = dp1.mVals[i];
          for (int j = 0; j < dp2.mSize; ++j) {
            final int k2 = dp2.mKeys[j];
            final int nextMove = numVars - 1 - (k2 >>> 16);
            final int d2 = k2 & 0xFFFF;
            final int totalD = d1 + d2 + (last1 > nextMove ? 1 : 0);
            if (totalD <= halfM) {
              a[totalD] = a[totalD].add(v1.multiply(dp2.mVals[j]));
            }
          }
        }
      }
    } else {
      for (final Map.Entry<PackedState, SparseDp> entry : currentLayer.entrySet()) {
        final PackedState state = entry.getKey();
        final SparseDp dp1 = entry.getValue();
        for (int r = 0; r < mN; ++r) {
          for (int c = 0; c < mN; ++c) {
            final int idx = r * mN + c;
            final int val = state.get(idx);
            if (val < mN) {
              final int upVal = r == 0 ? mN : state.get(idx - mN);
              final int leftVal = c == 0 ? mN : state.get(idx - 1);
              if (upVal > val && leftVal > val) {
                final PackedState nextState = state.increment(idx);
                final PackedState comp = nextState.complement(mN, numVars);
                final SparseDp dp2 = currentLayer.get(comp);
                if (dp2 == null) {
                  continue;
                }
                for (int i = 0; i < dp1.mSize; ++i) {
                  final int k1 = dp1.mKeys[i];
                  final int last1 = k1 >>> 16;
                  final int d1 = (k1 & 0xFFFF) + (last1 > idx ? 1 : 0);
                  if (d1 > halfM) {
                    continue;
                  }
                  final Z v1 = dp1.mVals[i];
                  for (int j = 0; j < dp2.mSize; ++j) {
                    final int k2 = dp2.mKeys[j];
                    final int nextMove = numVars - 1 - (k2 >>> 16);
                    final int d2 = k2 & 0xFFFF;
                    final int totalD = d1 + d2 + (idx > nextMove ? 1 : 0);
                    if (totalD <= halfM) {
                      a[totalD] = a[totalD].add(v1.multiply(dp2.mVals[j]));
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
    // Fill symmetric upper half a_{M - j} = a_j
    for (int d = 0; d <= halfM; ++d) {
      a[maxDescents - d] = a[d];
    }
    // Apply Eq. (5.9) (Descent Theorem)
    Z total = Z.ZERO;
    for (int j = 0; j <= maxDescents; ++j) {
      if (!a[j].isZero()) {
        total = total.add(a[j].multiply(Binomial.binomial(mN + kDim - j, kDim)));
      }
    }
    return total;
  }
}
