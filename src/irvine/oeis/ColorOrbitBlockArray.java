package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts color orbits of rectangles whose 2 by 2 blocks have prescribed numbers of distinct entries.
 * @author Gregory Morse
 */
public class ColorOrbitBlockArray extends UpperLeftTriangle {

  private static final int CACHED_WORDS = 1 << 20;
  private final Labelled[] mLabelled;
  private final Z[] mCoefficients;
  private final Z mFactorial;

  /**
   * Define the block rule and color count.
   * @param alphabet number of available colors
   * @param allColors require every color to occur
   * @param cardinalities permitted numbers of distinct colors in a block
   */
  public ColorOrbitBlockArray(final int alphabet, final boolean allColors, final int... cardinalities) {
    this(alphabet, allColors, false, cardinalities);
  }

  /**
   * Define orbits under cyclic translation of the colors.
   * @param alphabet number of available colors
   * @param cardinalities permitted numbers of distinct colors in a block
   */
  public ColorOrbitBlockArray(final int alphabet, final int... cardinalities) {
    this(alphabet, false, true, cardinalities);
  }

  private ColorOrbitBlockArray(final int alphabet, final boolean allColors, final boolean cyclic, final int[] cardinalities) {
    super(1, 2, 2, -1);
    if (alphabet < 1 || alphabet > 5) {
      throw new IllegalArgumentException();
    }
    final boolean[] allowed = new boolean[5];
    for (final int n : cardinalities) {
      allowed[n] = true;
    }
    mLabelled = new Labelled[alphabet + 1];
    mCoefficients = new Z[alphabet + 1];
    // A nonidentity cyclic translation fixes no individual color.
    mFactorial = cyclic ? Z.valueOf(alphabet) : Functions.FACTORIAL.z(alphabet);
    for (int q = 1; q <= alphabet; ++q) {
      final int n = alphabet - q;
      final Z choose = Binomial.binomial(alphabet, q);
      // Inclusion-exclusion for surjectivity; Burnside otherwise. A coloring
      // fixed by a color permutation can use only the fixed colors.
      final Z coefficient = cyclic ? (n == 0 ? Z.ONE : Z.ZERO)
        : allColors ? ((n & 1) == 0 ? choose : choose.negate()) : choose.multiply(derangements(n));
      mCoefficients[q] = coefficient;
      if (!coefficient.isZero()) {
        mLabelled[q] = new Labelled(q, allowed);
      }
    }
    hasRAM(true);
  }

  private static int derangements(final int n) {
    int a = 1;
    int b = 0;
    for (int k = 2; k <= n; ++k) {
      final int c = (k - 1) * (a + b);
      a = b;
      b = c;
    }
    return n == 0 ? a : b;
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    final int width = Math.min(rows, cols);
    final int height = Math.max(rows, cols);
    Z total = Z.ZERO;
    for (int q = 1; q < mLabelled.length; ++q) {
      if (mLabelled[q] != null) {
        total = total.add(mLabelled[q].count(height, width).multiply(mCoefficients[q]));
      }
    }
    return total.divide(mFactorial);
  }

  /**
   * Count transpose-symmetric squares of side n+1.
   * @param n sequence index
   * @return the number of color orbits
   */
  public Z symmetricSquare(final long n) {
    final int side = Math.toIntExact(n + 1);
    Z total = Z.ZERO;
    for (int q = 1; q < mLabelled.length; ++q) {
      if (mLabelled[q] != null) {
        total = total.add(mLabelled[q].symmetric(side).multiply(mCoefficients[q]));
      }
    }
    return total.divide(mFactorial);
  }

  private static final class Level {
    private final byte[] mUsed;
    private final byte[] mLast;
    private final int[] mChildren;

    private Level(final int q, final byte[] used, final byte[] last) {
      mUsed = used;
      mLast = last;
      mChildren = new int[used.length + 1];
      for (int i = 0; i < used.length; ++i) {
        mChildren[i + 1] = Math.addExact(mChildren[i], Math.min(q, used[i] + 1));
      }
    }

    private Level extend(final int q) {
      final byte[] used = new byte[mChildren[mUsed.length]];
      final byte[] last = new byte[used.length];
      for (int i = 0; i < mUsed.length; ++i) {
        for (int j = mChildren[i], a = 0; j < mChildren[i + 1]; ++j, ++a) {
          used[j] = (byte) Math.max(a + 1, mUsed[i]);
          last[j] = (byte) a;
        }
      }
      return new Level(q, used, last);
    }
  }

  private static final class Labelled {
    private final int mQ;
    private final int mLimbBits;
    private final long mLimbMask;
    private final int[][] mPrevious;
    private final boolean mAny;
    private final boolean mAll;
    private final Map<Integer, List<Z>> mCounts = new HashMap<>();
    private final Map<Integer, Strip> mStrips = new LinkedHashMap<>(16, 0.75f, true);
    private Strip mLargeStrip;
    private int mCached = 0;

    private Labelled(final int q, final boolean[] allowed) {
      mQ = q;
      mLimbBits = q == 5 ? 55 : 58;
      mLimbMask = (1L << mLimbBits) - 1;
      boolean any = false;
      boolean all = true;
      for (int k = 1; k <= Math.min(q, 4); ++k) {
        any |= allowed[k];
        all &= allowed[k];
      }
      mAny = any;
      mAll = all;
      mPrevious = new int[q * q * q][];
      for (int b = 0; b < q; ++b) {
        for (int x = 0; x < q; ++x) {
          for (int y = 0; y < q; ++y) {
            final int used = (1 << b) | (1 << x) | (1 << y);
            final int[] moves = new int[q];
            int n = 0;
            for (int a = 0; a < q; ++a) {
              if (allowed[Integer.bitCount(used | (1 << a))]) {
                moves[n++] = a;
              }
            }
            mPrevious[(b * q + x) * q + y] = Arrays.copyOf(moves, n);
          }
        }
      }
    }

    private final class Strip {
      private final int mWidth;
      private int[] mCanonical;
      private final Level[] mLevels;
      private int[] mOrbit;
      private long[] mWeight;
      private int mHeight = 1;
      private int mLimbs = 1;
      private int mBits = 1;

      private Strip(final int width) {
        this(width, true);
      }

      private Strip(final int width, final boolean rectangle) {
        mWidth = width;
        final int size = rectangle ? Z.valueOf(mQ).pow(width).intValueExact() : 0;
        mLevels = new Level[width + 1];
        mLevels[0] = new Level(mQ, new byte[] {0}, new byte[] {0});
        for (int i = 1; i <= width; ++i) {
          mLevels[i] = mLevels[i - 1].extend(mQ);
        }
        setOrbit(width);
        mWeight = new long[mOrbit.length];
        if (rectangle) {
          mCanonical = new int[size];
          final int[] colors = new int[mQ];
          for (int k = 0; k < size; ++k) {
            mCanonical[k] = canonical(k, width, colors);
          }
          Arrays.fill(mWeight, 1);
        }
      }

      private int canonical(final int row, final int width, final int[] colors) {
        Arrays.fill(colors, -1);
        int used = 0;
        int prefix = 0;
        int code = row;
        for (int i = 0; i < width; ++i, code /= mQ) {
          final int a = code % mQ;
          if (colors[a] < 0) {
            colors[a] = used++;
          }
          prefix = mLevels[i].mChildren[prefix] + colors[a];
        }
        return prefix;
      }

      private void setOrbit(final int width) {
        final byte[] sizes = mLevels[width].mUsed;
        mOrbit = new int[sizes.length];
        for (int k = 0; k < sizes.length; ++k) {
          int weight = 1;
          for (int a = 0; a < sizes[k]; ++a) {
            weight *= mQ - a;
          }
          mOrbit[k] = weight;
        }
      }

      private int memory() {
        return mCanonical.length + 2 * mWeight.length;
      }

      private long[] step(final long[] prior, final int col, final int suffix, final int limbs) {
        final Level lower = mLevels[col];
        final int prefixes = lower.mUsed.length;
        final int nextPrefixes = lower.mChildren[prefixes];
        final int stride = mQ * limbs;
        final long[] next = new long[Math.multiplyExact(Math.multiplyExact(suffix, nextPrefixes), stride)];
        for (int outer = 0; outer < suffix; ++outer) {
          final int target = outer * nextPrefixes * stride;
          for (int x = 0; x < mQ; ++x) {
            final int source = (outer * mQ + x) * prefixes * stride;
            for (int p = 0; p < prefixes; ++p) {
              final int start = source + p * stride;
              final int block = (lower.mLast[p] * mQ + x) * mQ;
              final int end = lower.mChildren[p + 1];
              for (int child = lower.mChildren[p], y = 0; child < end; ++child, ++y) {
                final int[] allowed = mPrevious[block + y];
                if (allowed.length != 0) {
                  final int dest = target + child * stride + x * limbs;
                  long carry = 0;
                  for (int w = 0; w < limbs; ++w) {
                    for (final int a : allowed) {
                      carry += prior[start + a * limbs + w];
                    }
                    next[dest + w] = carry & mLimbMask;
                    carry >>>= mLimbBits;
                  }
                }
              }
            }
          }
        }
        return next;
      }

      private Z extendRow() {
        // The count for a fixed lower row sums at most q^width old weights.
        // Each stored weight is for one labelled representative, not its orbit.
        final int bits = mBits + Integer.SIZE - Integer.numberOfLeadingZeros(mCanonical.length - 1);
        final int limbs = (bits + mLimbBits - 1) / mLimbBits;
        long[] frontier = new long[Math.multiplyExact(mCanonical.length, limbs)];
        for (int k = 0; k < mCanonical.length; ++k) {
          System.arraycopy(mWeight, mCanonical[k] * mLimbs, frontier, k * limbs, Math.min(limbs, mLimbs));
        }
        mWeight = null;
        int suffix = mCanonical.length / mQ;
        for (int col = 1; col < mWidth; ++col) {
          suffix /= mQ;
          // Keep canonical lower prefixes; unread upper digits remain labelled.
          frontier = step(frontier, col, suffix, limbs);
        }
        return collapse(frontier, limbs);
      }

      private Z collapse(final long[] frontier, final int limbs) {
        mWeight = new long[mOrbit.length * limbs];
        final long[] total = new long[limbs + 1];
        mBits = 1;
        final int stride = mQ * limbs;
        for (int k = 0; k < mOrbit.length; ++k) {
          long carry = 0;
          long sum = 0;
          for (int w = 0; w < limbs; ++w) {
            for (int x = 0; x < mQ; ++x) {
              carry += frontier[k * stride + x * limbs + w];
            }
            final long value = carry & mLimbMask;
            mWeight[k * limbs + w] = value;
            carry >>>= mLimbBits;
            if (value != 0) {
              mBits = Math.max(mBits, w * mLimbBits + Long.SIZE - Long.numberOfLeadingZeros(value));
            }
            // At most q! labelled rows have a given canonical representative.
            sum += total[w] + mOrbit[k] * value;
            total[w] = sum & mLimbMask;
            sum >>>= mLimbBits;
          }
          total[limbs] += sum;
        }
        mLimbs = limbs;
        Z out = Z.valueOf(total[limbs]);
        for (int w = limbs - 1; w >= 0; --w) {
          out = out.shiftLeft(mLimbBits).add(total[w]);
        }
        return out;
      }

      private void firstTriangleRow(final int col, final int prefix, final long[][] scratch) {
        final long[] weights = scratch[col - 1];
        if (col == mWidth) {
          long total = 0;
          for (final long value : weights) {
            total += value;
          }
          mWeight[prefix] = total;
          mBits = Math.max(mBits, Long.SIZE - Long.numberOfLeadingZeros(total));
          return;
        }
        final Level lower = mLevels[col];
        final long[] next = scratch[col];
        for (int y = 0, child = lower.mChildren[prefix]; child < lower.mChildren[prefix + 1]; ++y, ++child) {
          for (int x = 0; x < mQ; ++x) {
            long total = 0;
            for (final int a : mPrevious[(lower.mLast[prefix] * mQ + x) * mQ + y]) {
              total += weights[a];
            }
            next[x] = total;
          }
          firstTriangleRow(col + 1, child, scratch);
        }
      }

      private Z shrink(final int width) {
        final int size = Z.valueOf(mQ).pow(width).intValueExact();
        final int bits = mBits + Integer.SIZE - Integer.numberOfLeadingZeros(size - 1);
        final int limbs = (bits + mLimbBits - 1) / mLimbBits;
        int suffix = size / mQ;
        long[] frontier = new long[Math.multiplyExact(suffix, limbs)];
        final int[] colors = new int[mQ];
        final long[] old = new long[mLimbs];
        final int[] index = size <= 1 << 20 ? new int[size] : null;
        if (index != null) {
          for (int k = 0; k < size; ++k) {
            index[k] = canonical(k, width, colors);
          }
        }
        for (int k = 0; k < suffix; ++k) {
          final int x = k % mQ;
          final int[] allowed = mPrevious[(x * mQ + x) * mQ];
          if (allowed.length == 0) {
            continue;
          }
          Arrays.fill(old, 0);
          for (final int a : allowed) {
            final int code = k * mQ + a;
            final int row = index == null ? canonical(code, width, colors) : index[code];
            for (int j = 0; j < mLimbs; ++j) {
              old[j] += mWeight[row * mLimbs + j];
            }
          }
          long carry = 0;
          for (int j = 0; j < limbs; ++j) {
            carry += j < old.length ? old[j] : 0;
            frontier[k * limbs + j] = carry & mLimbMask;
            carry >>>= mLimbBits;
          }
        }
        mWeight = null;
        // The low digit is now the carry, not an unread upper digit.
        suffix /= mQ;
        for (int col = 1; col < width - 1; ++col) {
          suffix /= mQ;
          frontier = step(frontier, col, suffix, limbs);
        }
        setOrbit(width - 1);
        return collapse(frontier, limbs);
      }

      private Z triangle() {
        // The first diagonal block has equal off-diagonal entries x. With
        // the first new diagonal color fixed at 0, count the old diagonal
        // possibilities. The rest of the uniform first row can be summed
        // as a one-digit automaton instead of storing a labelled frontier.
        final long[][] scratch = new long[mWidth][mQ];
        for (int x = 0; x < mQ; ++x) {
          scratch[0][x] = mPrevious[(x * mQ + x) * mQ].length;
        }
        firstTriangleRow(1, 0, scratch);
        if (mWidth == 1) {
          return Z.valueOf(mWeight[0]).multiply(mQ);
        }
        Z total = Z.ZERO;
        for (int width = mWidth; width > 1; --width) {
          total = shrink(width);
        }
        return total;
      }

      private void extend(final int height, final List<Z> counts) {
        while (mHeight < height) {
          final Z next = extendRow();
          if (++mHeight - 2 == counts.size()) {
            counts.add(next);
          }
        }
      }
    }

    private Z symmetric(final int side) {
      if (side < 2 || mAll) {
        return Z.valueOf(mQ).pow((long) side * (side + 1) / 2);
      }
      if (!mAny) {
        return Z.ZERO;
      }
      return new Strip(side - 1, false).triangle();
    }

    private Z count(final int height, final int width) {
      if (width < 2 || mAll) {
        return Z.valueOf(mQ).pow((long) height * width);
      }
      if (!mAny) {
        return Z.ZERO;
      }
      final List<Z> counts = mCounts.computeIfAbsent(width, k -> new ArrayList<>());
      if (counts.size() <= height - 2) {
        Strip strip = mStrips.remove(width);
        final Strip large = mLargeStrip;
        mLargeStrip = null;
        if (strip == null) {
          strip = large != null && large.mWidth == width ? large : new Strip(width);
        } else {
          mCached -= strip.memory();
        }
        strip.extend(height, counts);
        final int weight = strip.memory();
        if (weight > CACHED_WORDS) {
          mLargeStrip = strip;
        } else {
          while (weight + mCached > CACHED_WORDS || mStrips.size() >= 16) {
            final int old = mStrips.keySet().iterator().next();
            mCached -= mStrips.remove(old).memory();
          }
          mStrips.put(width, strip);
          mCached += weight;
        }
      }
      return counts.get(height - 2);
    }
  }
}
