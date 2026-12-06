package irvine.oeis.a007;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A007760 Number of bounded solid partitions of height &lt;= n in an n X n X n cube.
 * @author Sean A. Irvine
 */
public class A007760 extends Sequence0 {

  private int mN = -1;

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

  // Reverse the bits of each 4-bit nibble and reverse cell order:
  // complement(grid)[idx] = n - grid[numVars - 1 - idx]
  private long complement(final long packed, final int numVars) {
    long res = 0L;
    for (int i = 0; i < numVars; ++i) {
      final long val = (packed >>> (i << 2)) & 0xFL;
      final long compVal = mN - val;
      res |= compVal << ((numVars - 1 - i) << 2);
    }
    return res;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    if (mN == 1) {
      return Z.TWO;
    }
    if (mN > 8) {
      throw new UnsupportedOperationException("Packed state supports n <= 8");
    }

    final int kDim = mN * mN * mN;
    final int maxDescents = kDim - 3 * mN + 2; // Eq. (5.11)
    final int halfM = maxDescents / 2;
    final int numVars = mN * mN;
    final int midWeight = kDim / 2;

    // Map<PackedLongState, SparseDp>
    Map<Long, SparseDp> currentLayer = new HashMap<>();
    final SparseDp initDp = new SparseDp(1);
    initDp.add(0, Z.ONE); // lastMove = 0, descents = 0
    currentLayer.put(0L, initDp);

    // Traverse only up to midWeight = floor(n^3 / 2)
    for (int w = 0; w < midWeight; ++w) {
      final Map<Long, SparseDp> nextLayer = new HashMap<>(currentLayer.size() * 2);
      for (final Map.Entry<Long, SparseDp> entry : currentLayer.entrySet()) {
        final long packed = entry.getKey();
        final SparseDp dp = entry.getValue();

        for (int r = 0; r < mN; ++r) {
          for (int c = 0; c < mN; ++c) {
            final int idx = r * mN + c;
            final int shift = idx << 2;
            final int val = (int) ((packed >>> shift) & 0xFL);
            if (val < mN) {
              final int upVal = r == 0 ? mN : (int) ((packed >>> ((idx - mN) << 2)) & 0xFL);
              final int leftVal = c == 0 ? mN : (int) ((packed >>> ((idx - 1) << 2)) & 0xFL);
              if (upVal > val && leftVal > val) {
                final long nextPacked = packed + (1L << shift);
                SparseDp nextDp = nextLayer.get(nextPacked);
                if (nextDp == null) {
                  nextDp = new SparseDp(4);
                  nextLayer.put(nextPacked, nextDp);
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
      // Even n^3: combine midWeight with itself via complement
      for (final Map.Entry<Long, SparseDp> entry : currentLayer.entrySet()) {
        final long packed = entry.getKey();
        final long comp = complement(packed, numVars);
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
            // In the reversed walk from comp -> S_0, the first move after midWeight
            // corresponds to the complementary cell of last2: (numVars - 1 - last2)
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
      // Odd n^3: step across the middle edge (from weight midWeight to midWeight + 1)
      for (final Map.Entry<Long, SparseDp> entry : currentLayer.entrySet()) {
        final long packed = entry.getKey();
        final SparseDp dp1 = entry.getValue();

        for (int r = 0; r < mN; ++r) {
          for (int c = 0; c < mN; ++c) {
            final int idx = r * mN + c;
            final int shift = idx << 2;
            final int val = (int) ((packed >>> shift) & 0xFL);
            if (val < mN) {
              final int upVal = r == 0 ? mN : (int) ((packed >>> ((idx - mN) << 2)) & 0xFL);
              final int leftVal = c == 0 ? mN : (int) ((packed >>> ((idx - 1) << 2)) & 0xFL);
              if (upVal > val && leftVal > val) {
                final long nextPacked = packed + (1L << shift);
                final long comp = complement(nextPacked, numVars);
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
