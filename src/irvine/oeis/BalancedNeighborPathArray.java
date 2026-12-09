package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerComposition;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts equal-frequency rectangular arrays with one directed neighbor rule.
 * The chosen neighbor may be equal or one smaller modulo the alphabet size.
 * @author Gregory Morse
 */
public class BalancedNeighborPathArray extends UpperLeftTriangle {

  /** Direction of the predecessor. */
  public enum Direction {
    /** Vertical paths. */
    NORTH,
    /** Horizontal paths. */
    WEST,
    /** Antidiagonal paths. */
    NORTHEAST
  }

  private static final Map<Z, Z> ONE = Map.of(Z.ZERO, Z.ONE);
  private final Direction mDirection;
  private int mColors = 0;
  private int mDigitBits = 0;
  private int mPathLength = 0;
  private int mPower = 0;
  private Map<Z, Z> mColumn;
  private Map<Z, Z> mLowerPower;
  private Map<Z, Z> mHigherPower;
  private DenseVertical mDense;

  /**
   * Create the table read by antidiagonals from the (1,1) element.
   * @param direction the required predecessor direction
   */
  public BalancedNeighborPathArray(final Direction direction) {
    super(1, 1, 1, -1);
    mDirection = direction;
    hasRAM(true);
  }

  private static Z[] units(final int rows, final int digitBits) {
    final Z[] result = new Z[rows];
    for (int c = 0; c < rows; ++c) {
      result[c] = Z.ONE.shiftLeft((long) digitBits * c);
    }
    return result;
  }

  private static Map<Z, Z> profiles(final int length, final Z[] one) {
    final int colors = one.length;
    List<Map<Z, Z>> paths = new ArrayList<>();
    for (final Z monomial : one) {
      paths.add(Map.of(monomial, Z.ONE));
    }
    for (int size = 1; size < length; ++size) {
      final List<Map<Z, Z>> next = new ArrayList<>();
      for (int c = 0; c < colors; ++c) {
        next.add(new HashMap<>());
      }
      for (int c = 0; c < colors; ++c) {
        final int other = (c + 1) % colors;
        final int color = c;
        paths.get(c).forEach((term, weight) -> {
          next.get(color).merge(term.add(one[color]), weight, Z::add);
          next.get(other).merge(term.add(one[other]), weight, Z::add);
        });
      }
      paths = next;
    }
    final Map<Z, Z> result = new HashMap<>();
    for (final Map<Z, Z> last : paths) {
      last.forEach((term, weight) -> result.merge(term, weight, Z::add));
    }
    return result;
  }

  private static Map<Z, Z> multiply(final Map<Z, Z> a, final Map<Z, Z> b) {
    if (a == ONE) {
      return b;
    }
    final Map<Z, Z> result = new HashMap<>();
    a.forEach((x, weight) -> b.forEach((y, scale) -> {
      final Z value = scale.isOne() ? weight : weight.multiply(scale);
      result.merge(x.add(y), value, Z::add);
    }));
    return result;
  }

  private static Z coefficient(final Z target, final Map<Z, Z> a, final Map<Z, Z> b) {
    if (a.size() > b.size()) {
      return coefficient(target, b, a);
    }
    Z result = Z.ZERO;
    for (final Map.Entry<Z, Z> entry : a.entrySet()) {
      final Z other = b.get(target.subtract(entry.getKey()));
      if (other != null) {
        result = result.add(entry.getValue().multiply(other));
      }
    }
    return result;
  }

  private Z paths(final Z target, final Z[] one, final int digitBits, final int length, final int copies) {
    final int high = copies / 2 + copies % 2;
    if (mColors != one.length || mDigitBits != digitBits || mPathLength != length || mPower > high) {
      mColors = one.length;
      mDigitBits = digitBits;
      mPathLength = length;
      mPower = 0;
      mColumn = profiles(length, one);
      Map<Z, Z> half = ONE;
      if (mDirection == Direction.NORTHEAST) {
        // Every shorter path length occurs once on each side of the longest paths.
        for (int j = length - 1; j > 0; --j) {
          half = multiply(half, profiles(j, one));
        }
      }
      mLowerPower = half;
      mHigherPower = half;
    }
    while (mPower < high) {
      mLowerPower = mHigherPower;
      mHigherPower = multiply(mHigherPower, mColumn);
      ++mPower;
    }
    return coefficient(target, mHigherPower, (copies & 1) == 0 ? mHigherPower : mLowerPower);
  }

  // For a short horizontal path, group rows by their starting color
  // and run-length composition. The boundary stores counts already
  // supplied to the current color and its next few cyclic successors.
  private static final class ShortRows {
    private final int mWidth;
    private final int[] mFactorials;
    private final List<int[]> mProfiles = new ArrayList<>();
    private final List<Map<Integer, Integer>> mTransitions = new ArrayList<>();

    private ShortRows(final int width) {
      mWidth = width;
      mFactorials = new int[width + 1];
      mFactorials[0] = 1;
      int states = 1;
      for (int j = 1; j <= width; ++j) {
        mFactorials[j] = j * mFactorials[j - 1];
        if (j < width) {
          states *= width + 1;
        }
        final IntegerComposition compositions = new IntegerComposition(width, j);
        int[] profile;
        while ((profile = compositions.next()) != null) {
          mProfiles.add(profile);
        }
      }
      for (int state = 0; state < states; ++state) {
        final int[] available = new int[width];
        int code = state;
        for (int j = 0; j < width; ++j) {
          available[j] = width - code % (width + 1);
          code /= width + 1;
        }
        final Map<Integer, Integer> edges = new HashMap<>();
        fill(available, 0, mFactorials[width], edges);
        mTransitions.add(edges);
      }
    }

    private void fill(final int[] available, final int pos, final int weight, final Map<Integer, Integer> edges) {
      if (pos == mProfiles.size()) {
        if (available[0] == 0) {
          int next = 0;
          for (int j = mWidth - 1; j > 0; --j) {
            next = next * (mWidth + 1) + mWidth - available[j];
          }
          edges.merge(next, weight, Integer::sum);
        }
        return;
      }
      final int[] profile = mProfiles.get(pos);
      int max = mWidth;
      for (int j = 0; j < profile.length; ++j) {
        max = Math.min(max, available[j] / profile[j]);
      }
      for (int copies = 0; copies <= max; ++copies) {
        fill(available, pos + 1, weight / mFactorials[copies], edges);
        if (copies != max) {
          for (int j = 0; j < profile.length; ++j) {
            available[j] -= profile[j];
          }
        }
      }
      for (int j = 0; j < profile.length; ++j) {
        available[j] += max * profile[j];
      }
    }

    private Z trace(final int colors) {
      final int states = mTransitions.size();
      Z total = Z.ZERO;
      for (int start = 0; start < states; ++start) {
        Z[] a = new Z[states];
        a[start] = Z.ONE;
        for (int j = 0; j < colors; ++j) {
          final Z[] b = new Z[states];
          for (int state = 0; state < states; ++state) {
            if (a[state] != null) {
              for (final Map.Entry<Integer, Integer> edge : mTransitions.get(state).entrySet()) {
                final int next = edge.getKey();
                final Z weight = a[state].multiply(edge.getValue());
                b[next] = b[next] == null ? weight : b[next].add(weight);
              }
            }
          }
          a = b;
        }
        if (a[start] != null) {
          total = total.add(a[start]);
        }
      }
      return total;
    }

    private static Z count(final int rows, final int columns) {
      final ShortRows transfer = new ShortRows(columns);
      final Z denominator = Z.valueOf(transfer.mFactorials[columns]).pow(rows);
      return transfer.trace(rows).multiply(Functions.FACTORIAL.z(rows - 1)).divide(denominator);
    }
  }

  // An unboxed accelerator for small vertical coefficient products.
  // The last color count is determined by the total degree of the layer.
  private static final class DenseVertical {
    private static final class Layer {
      private final long[] mValues;
      private final int[] mIndices;
      private int mSize = 0;

      private Layer(final int size) {
        mValues = new long[size];
        mIndices = new int[size];
      }

      private void clear() {
        for (int j = 0; j < mSize; ++j) {
          mValues[mIndices[j]] = 0;
        }
        mSize = 0;
      }

      private void add(final int index, final long value) {
        if (mValues[index] == 0) {
          mIndices[mSize++] = index;
        }
        mValues[index] += value;
      }
    }

    private final int mRows;
    private final int mBits;
    private final int mMask;
    private final long mGuard;
    private final long mCapacityWithGuard;
    private final long[] mColumnKeys;
    private final int[] mColumnIndices;
    private final long[] mColumnWeights;
    private int mColumnSize = 0;
    private Layer mPrevious;
    private Layer mCurrent;
    private int mPower = 0;

    private DenseVertical(final int rows, final int bits) {
      mRows = rows;
      mBits = bits;
      mMask = (1 << bits) - 1;
      long guard = 0;
      for (int j = 0; j < rows; ++j) {
        guard |= 1L << (bits + j * (bits + 1));
      }
      mGuard = guard;
      mCapacityWithGuard = (guard << 1) - (guard >>> bits);
      final Map<Z, Z> columns = profiles(rows, units(rows, bits + 1));
      mColumnKeys = new long[columns.size()];
      mColumnIndices = new int[columns.size()];
      mColumnWeights = new long[columns.size()];
      for (final Map.Entry<Z, Z> entry : columns.entrySet()) {
        final long key = entry.getKey().longValueExact();
        if ((key & guard) == 0) {
          int index = 0;
          for (int j = 0; j + 1 < rows; ++j) {
            index |= ((int) (key >>> (j * (bits + 1))) & mMask) << (j * bits);
          }
          mColumnKeys[mColumnSize] = key;
          mColumnIndices[mColumnSize] = index;
          mColumnWeights[mColumnSize++] = entry.getValue().longValueExact();
        }
      }
      final int states = 1 << (bits * (rows - 1));
      mPrevious = new Layer(states);
      mCurrent = new Layer(states);
      mCurrent.add(0, 1);
    }

    private long expand(int index, int degree) {
      long key = 0;
      for (int j = 0; j + 1 < mRows; ++j) {
        final int count = index & mMask;
        key |= (long) count << (j * (mBits + 1));
        degree -= count;
        index >>>= mBits;
      }
      return key | ((long) degree << ((mRows - 1) * (mBits + 1)));
    }

    private void advance() {
      mPrevious.clear();
      for (int j = 0; j < mCurrent.mSize; ++j) {
        final int index = mCurrent.mIndices[j];
        final long key = expand(index, mPower * mRows);
        final long weight = mCurrent.mValues[index];
        for (int p = 0; p < mColumnSize; ++p) {
          final long sum = key + mColumnKeys[p];
          if (((mCapacityWithGuard - sum) & mGuard) == mGuard) {
            mPrevious.add(index + mColumnIndices[p], weight * mColumnWeights[p]);
          }
        }
      }
      final Layer old = mPrevious;
      mPrevious = mCurrent;
      mCurrent = old;
      ++mPower;
    }

    private Z count(final int columns, final int half) {
      while (mPower < half) {
        advance();
      }
      final Layer complement = (columns & 1) == 0 ? mCurrent : mPrevious;
      int packed = 0;
      for (int j = 0; j + 1 < mRows; ++j) {
        packed |= columns << (j * mBits);
      }
      final long guarded = expand(packed, columns * mRows) | mGuard;
      Z result = Z.ZERO;
      for (int j = 0; j < mCurrent.mSize; ++j) {
        final int index = mCurrent.mIndices[j];
        if (((guarded - expand(index, half * mRows)) & mGuard) == mGuard) {
          final long other = complement.mValues[packed - index];
          if (other != 0) {
            result = result.add(Z.valueOf(mCurrent.mValues[index]).multiply(other));
          }
        }
      }
      return result;
    }
  }

  @Override
  public Z matrixElement(final int rows, final int columns) {
    if (rows == 1) {
      return Z.ONE;
    }
    if (columns == 1) {
      return mDirection == Direction.NORTH ? Z.ONE : Functions.FACTORIAL.z(rows - 1);
    }
    if (rows == 2) {
      return Binomial.binomial(2L * columns, columns).divide2();
    }
    if (mDirection == Direction.WEST && columns <= 4 && columns <= rows) {
      return ShortRows.count(rows, columns);
    }
    if (mDirection == Direction.NORTH) {
      final int half = columns / 2 + columns % 2;
      final int width = Integer.SIZE - Integer.numberOfLeadingZeros(columns);
      final int columnWeightBits = Integer.SIZE - Integer.numberOfLeadingZeros(rows) + rows - 1;
      if ((long) width * (rows - 1) <= 20 && rows < (1L << (width + 1)) && (long) half * columnWeightBits <= 62) {
        // The entire unbalanced ensemble has fewer than 2^62 words,
        // so all integer coefficient products and additions fit in long.
        if (mDense == null || mDense.mRows != rows || mDense.mBits != width || mDense.mPower > half) {
          mDense = new DenseVertical(rows, width);
        }
        return mDense.count(columns, half).divide(rows);
      }
    }
    // Each digit exceeds the total number of cells; round to whole bytes
    // so consecutive terms usually reuse the same packed powers.
    final int bits = Long.SIZE - Long.numberOfLeadingZeros((long) rows * columns);
    final int digitBits = (bits + 7) & ~7;
    final Z[] one = units(rows, digitBits);
    Z target = Z.ZERO;
    for (final Z monomial : one) {
      target = target.add(monomial.multiply(columns));
    }
    if (mDirection == Direction.NORTH) {
      return paths(target, one, digitBits, rows, columns).divide(rows);
    }
    if (mDirection == Direction.WEST) {
      return paths(target, one, digitBits, columns, rows).divide(rows);
    }
    // Global cyclic color shifts act freely and choose each corner color once.
    return paths(target, one, digitBits, Math.min(rows, columns), Math.abs(rows - columns) + 1).divide(rows);
  }
}
