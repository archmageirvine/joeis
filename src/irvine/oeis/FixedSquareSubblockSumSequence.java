package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Counts arrays of squares with a prescribed sum in every square subblock of a fixed side.
 * @author Gregory Morse
 */
public class FixedSquareSubblockSumSequence extends AbstractSequence {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);

  private static final class Seed {
    private final Z[][] mRows;
    private final Z[][] mCols;
    private final int mMultiplicity;

    private Seed(final Z[][] rows, final Z[][] cols, final int multiplicity) {
      mRows = rows;
      mCols = cols;
      mMultiplicity = multiplicity;
    }
  }

  private final int mSide;
  private final int mMask;
  private final List<Integer> mSquares = new ArrayList<>();
  private final List<Polynomial<Z>> mSlotCounts = new ArrayList<>();
  private final List<List<Integer>> mSeeds = new ArrayList<>();
  private final Map<Integer, List<Seed>> mPhase = new HashMap<>();
  private final Map<List<Integer>, Z[]> mSupport = new HashMap<>();
  private int mN;

  /**
   * Construct the sequence. The square values through the prescribed sum must have
   * distinct unordered pair sums.
   * @param offset side length of the first term
   * @param side fixed side length of a subblock
   * @param sum prescribed subblock sum
   */
  public FixedSquareSubblockSumSequence(final int offset, final int side, final int sum) {
    super(offset);
    if (side < 2 || side >= Integer.SIZE - 1 || offset < side || sum < 0) {
      throw new IllegalArgumentException();
    }
    mN = offset - 1;
    mSide = side;
    mMask = (1 << side) - 1;
    mSquares.add(0);
    for (int k = 1; k <= sum / k; ++k) {
      mSquares.add(k * k);
    }
    final Set<Long> pairSums = new HashSet<>();
    final Z[] coefficients = new Z[sum + 1];
    Arrays.fill(coefficients, Z.ZERO);
    for (final int a : mSquares) {
      coefficients[a] = Z.ONE;
      for (final int b : mSquares) {
        if (b >= a && !pairSums.add((long) a + b)) {
          throw new IllegalArgumentException("The square pair sums must be distinct");
        }
      }
    }
    final Polynomial<Z> alphabet = Polynomial.create(coefficients);
    for (int size = 0; size <= side; ++size) {
      mSlotCounts.add(RING.pow(alphabet, size, sum));
    }
    seeds(new int[side * side], 0, sum);
  }

  private void seeds(final int[] seed, final int pos, final int sum) {
    if (pos == seed.length) {
      if (sum == 0) {
        final List<Integer> values = new ArrayList<>();
        for (final int v : seed) {
          values.add(v);
        }
        mSeeds.add(values);
      }
    } else {
      for (final int v : mSquares) {
        if (v > sum) {
          break;
        }
        seed[pos] = v;
        seeds(seed, pos + 1, sum - v);
      }
    }
  }

  private void orders(final int phase, final int[] order, final int pos, final int used, final List<int[]> result) {
    if (pos == order.length) {
      result.add(order.clone());
    } else {
      // Only equally repeated residue classes can be interchanged.
      final int lo = pos < phase ? 0 : phase;
      final int hi = pos < phase ? phase : mSide;
      for (int k = lo; k < hi; ++k) {
        final int b = 1 << k;
        if ((used & b) == 0) {
          order[pos] = k;
          orders(phase, order, pos + 1, used | b, result);
        }
      }
    }
  }

  private Z[] supported(final List<Integer> vector) {
    return mSupport.computeIfAbsent(vector, v -> {
      final Z[] counts = new Z[mMask + 1];
      for (int mask = 0; mask <= mMask; ++mask) {
        int sum = 0;
        for (int j = 0; j < mSide; ++j) {
          if ((mask & 1 << j) != 0) {
            sum += v.get(j);
          }
        }
        counts[mask] = mSlotCounts.get(Integer.bitCount(mask)).coeff(sum);
      }
      return counts;
    });
  }

  private List<Seed> phase(final int phase) {
    final List<int[]> permutations = new ArrayList<>();
    orders(phase, new int[mSide], 0, 0, permutations);
    final Set<List<Integer>> unseen = new LinkedHashSet<>(mSeeds);
    final List<Seed> result = new ArrayList<>();
    while (!unseen.isEmpty()) {
      final List<Integer> s = unseen.iterator().next();
      int multiplicity = 0;
      for (final int[] r : permutations) {
        for (final int[] c : permutations) {
          final List<Integer> image = new ArrayList<>();
          for (final int x : r) {
            for (final int y : c) {
              image.add(s.get(x * mSide + y));
            }
          }
          if (unseen.remove(image)) {
            ++multiplicity;
          }
        }
      }
      final Z[][] rows = new Z[mSide][];
      final Z[][] cols = new Z[mSide][];
      for (int i = 0; i < mSide; ++i) {
        rows[i] = supported(s.subList(i * mSide, (i + 1) * mSide));
        final List<Integer> col = new ArrayList<>();
        for (int j = 0; j < mSide; ++j) {
          col.add(s.get(j * mSide + i));
        }
        cols[i] = supported(col);
      }
      result.add(new Seed(rows, cols, multiplicity));
    }
    return result;
  }

  private Z[] powers(final Z[] counts, final int repeats, final boolean invert) {
    final Z[] result = new Z[counts.length];
    for (int j = 0; j < counts.length; ++j) {
      result[j] = counts[j].pow(repeats);
    }
    if (invert) {
      // Convert "all changes lie in this subset" to "union of changes equals this subset".
      for (int bit = 1; bit <= mMask; bit <<= 1) {
        for (int mask = 0; mask <= mMask; ++mask) {
          if ((mask & bit) != 0) {
            result[mask] = result[mask].subtract(result[mask ^ bit]);
          }
        }
      }
    }
    return result;
  }

  private Z compatible(final Z[][] rows, final Z[][] cols, final int[] forbidden, final int row) {
    if (row == mSide) {
      Z result = Z.ONE;
      for (int c = 0; c < mSide; ++c) {
        result = result.multiply(cols[c][mMask ^ forbidden[c]]);
      }
      return result;
    }
    final int ri = 1 << row;
    Z result = Z.ZERO;
    for (int mask = 0; mask <= mMask; ++mask) {
      if (!rows[row][mask].isZero()) {
        for (int c = 0; c < mSide; ++c) {
          if ((mask & 1 << c) != 0) {
            forbidden[c] ^= ri;
          }
        }
        result = result.add(rows[row][mask].multiply(compatible(rows, cols, forbidden, row + 1)));
        for (int c = 0; c < mSide; ++c) {
          if ((mask & 1 << c) != 0) {
            forbidden[c] ^= ri;
          }
        }
      }
    }
    return result;
  }

  @Override
  public Z next() {
    ++mN;
    final int phase = mN % mSide;
    final int full = mN / mSide - 1;
    final List<Map<Z[], Z[]>> rowWeights = List.of(new HashMap<>(), new HashMap<>());
    final List<Map<Z[], Z[]>> colWeights = List.of(new HashMap<>(), new HashMap<>());
    final Z[][] rows = new Z[mSide][];
    final Z[][] cols = new Z[mSide][];
    Z result = Z.ZERO;
    for (final Seed seed : mPhase.computeIfAbsent(phase, this::phase)) {
      for (int r = 0; r < mSide; ++r) {
        final int add = r < phase ? 1 : 0;
        rows[r] = rowWeights.get(add).computeIfAbsent(seed.mRows[r], a -> powers(a, full + add, true));
        cols[r] = colWeights.get(add).computeIfAbsent(seed.mCols[r], a -> powers(a, full + add, false));
      }
      // Distinct square pair sums forbid both row and column changes at a cell.
      result = result.add(compatible(rows, cols, new int[mSide], 0).multiply(seed.mMultiplicity));
    }
    return result;
  }
}
