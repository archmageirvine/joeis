package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;

/**
 * Transfers for binary grids with linearly many profiles or sparse tails.
 * @author Gregory Morse
 */
final class BinaryTripleGridProfiles {

  interface Counter {
    Z count(int length);
  }

  private BinaryTripleGridProfiles() {
  }

  static final class ProfileStrip implements Counter {
    private final Z[] mWords;
    private final int[][][] mIntervals;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[][] mWeights;

    ProfileStrip(final int width, final int forbidden, final int pair) {
      mWords = new Z[2 * width];
      final int[] starts = new int[5];
      Z evens = Z.ZERO;
      for (int j = 0; j < width; j += 2) {
        evens = evens.setBit(j);
      }
      final Z mask = Z.ONE.shiftLeft(width).subtract(1);
      final Z[] parity = {evens, mask.xor(evens)};
      int n = 0;
      // Each row alternates until its cut, then stays constant.
      for (int g = 0; g < 4; ++g) {
        starts[g] = n;
        for (int cut = g & 1; cut < width; cut += 2) {
          final Z prefix = Z.ONE.shiftLeft(cut).subtract(1);
          final Z tail = ((g ^ g >>> 1) & 1) == 0 ? Z.ZERO : mask.xor(prefix);
          mWords[n++] = parity[(g >>> 1) ^ 1].and(prefix).or(tail);
        }
      }
      starts[4] = n;
      mIntervals = new int[n][n][];
      mWeights = new Z[n][n];
      Z total = Z.ZERO;
      for (int b = 0; b < n; ++b) {
        final Z bBar = mask.xor(mWords[b]);
        for (int c = 0; c < n; ++c) {
          final Z cBar = mask.xor(mWords[c]);
          final Z[] positions = {bBar.and(cBar), bBar.and(mWords[c]), mWords[b].and(cBar), mWords[b].and(mWords[c])};
          final boolean allowed = pair < 0 || positions[pair].isZero();
          mWeights[c][b] = allowed ? Z.ONE : Z.ZERO;
          if (allowed) {
            total = total.add(1);
          }
          mIntervals[b][c] = pair >= 0 ? allowed ? new int[] {0, n} : new int[0]
            : intervals(positions, parity, starts, forbidden);
        }
      }
      mTotals.add(Z.ONE);
      mTotals.add(Z.valueOf(n));
      mTotals.add(total);
    }

    private static int[] intervals(final Z[] positions, final Z[] parity, final int[] starts, final int forbidden) {
      Z ones = Z.ZERO;
      Z zeroes = Z.ZERO;
      for (int q = 0; q < positions.length; ++q) {
        if ((forbidden & (1 << q)) != 0) {
          ones = ones.or(positions[q]);
        }
        if ((forbidden & (16 << q)) != 0) {
          zeroes = zeroes.or(positions[q]);
        }
      }
      final int[] result = new int[8];
      int n = 0;
      if (ones.and(zeroes).isZero()) {
        // For each initial bit and cut parity, every column bounds the cut
        // from one side or imposes a constant bit.
        for (int g = 0; g < 4; ++g) {
          final int p = g & 1;
          final boolean tailOne = ((g ^ g >>> 1) & 1) != 0;
          final Z same = tailOne ? ones : zeroes;
          final Z other = tailOne ? zeroes : ones;
          if (other.and(parity[p]).isZero()) {
            final Z early = same.and(parity[1 - p]);
            final int lo = starts[g] + Math.max(0, (other.bitLength() - p) / 2);
            final int hi = early.isZero() ? starts[g + 1]
              : Math.min(starts[g + 1], starts[g] + (early.getLowestSetBit() - p + 1) / 2);
            if (lo < hi) {
              result[n++] = lo;
              result[n++] = hi;
            }
          }
        }
      }
      return Arrays.copyOf(result, n);
    }

    @Override
    public Z count(final int height) {
      final int size = mWords.length;
      final Z[] prefix = new Z[size + 1];
      prefix[0] = Z.ZERO;
      while (height >= mTotals.size()) {
        final Z[][] next = new Z[size][size];
        Z total = Z.ZERO;
        for (int b = 0; b < size; ++b) {
          for (int a = 0; a < size; ++a) {
            prefix[a + 1] = prefix[a].add(mWeights[b][a]);
          }
          for (int c = 0; c < size; ++c) {
            final int[] intervals = mIntervals[b][c];
            Z ways = Z.ZERO;
            for (int k = 0; k < intervals.length; k += 2) {
              ways = ways.add(prefix[intervals[k + 1]].subtract(prefix[intervals[k]]));
            }
            next[c][b] = ways;
            total = total.add(ways);
          }
        }
        mWeights = next;
        mTotals.add(total);
      }
      return mTotals.get(height);
    }
  }

  static final class TailStrip implements Counter {
    private static final int FORBIDDEN = 1 << 3 | 1 << 5;
    private final Z[] mColumns;
    private final int mTailMask;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[] mWeights;

    TailStrip(final int height) {
      // State: last two bits and a flag for any zero before those bits.
      Z[] columns = new Z[8];
      Arrays.fill(columns, Z.ZERO);
      columns[0] = Z.ONE;
      for (int r = 0; r < height; ++r) {
        final Z[] next = new Z[8];
        Arrays.fill(next, Z.ZERO);
        for (int s = 0; s < columns.length; ++s) {
          for (int bit = 0; bit < 2; ++bit) {
            final int word = (s & 3) << 1 | bit;
            if (r < 2 || (FORBIDDEN & 1 << word) == 0) {
              final int dest = (s & 4) | (word & 3) | (r < height - 2 && bit == 0 ? 4 : 0);
              next[dest] = next[dest].add(columns[s]);
            }
          }
        }
        columns = next;
      }
      mColumns = columns;
      mWeights = columns;
      mTailMask = (1 << Math.min(2, height)) - 1;
      mTotals.add(Z.ONE);
      mTotals.add(sum(columns));
    }

    private static Z sum(final Z[] terms) {
      Z total = Z.ZERO;
      for (final Z value : terms) {
        total = total.add(value);
      }
      return total;
    }

    @Override
    public Z count(final int width) {
      while (width >= mTotals.size()) {
        final Z[] next = new Z[mColumns.length];
        for (int right = 0; right < next.length; ++right) {
          Z compatible = Z.ZERO;
          for (int left = 0; left < mWeights.length; ++left) {
            // After a zero, ones are at least three positions apart.
            // Two early-zero columns cannot cover three common rows.
            if ((left & right & 4) == 0 && ((left | right) & 3) == mTailMask) {
              compatible = compatible.add(mWeights[left]);
            }
          }
          next[right] = compatible.multiply(mColumns[right]);
        }
        mWeights = next;
        mTotals.add(sum(next));
      }
      return mTotals.get(width);
    }
  }
}
