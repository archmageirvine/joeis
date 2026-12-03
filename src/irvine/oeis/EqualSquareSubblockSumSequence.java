package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;

/**
 * Counts arrays of squares with a prescribed sum in every square subblock of side n-1, n-2, or n-3.
 * @author Gregory Morse
 */
public class EqualSquareSubblockSumSequence extends AbstractSequence {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final int mSum;
  private final int mThickness;
  private final Map<List<Integer>, Z[]> mCorners = new HashMap<>();
  private final List<Integer> mSquares = new ArrayList<>();
  private final boolean[] mIsSquare;
  private final Polynomial<Z> mAlphabet;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset side length of the first term
   * @param sum prescribed sum of each subblock of side one less than the array
   */
  public EqualSquareSubblockSumSequence(final int offset, final int sum) {
    this(offset, sum, 1);
  }

  /**
   * Construct the sequence.
   * @param offset side length of the first term
   * @param sum prescribed subblock sum
   * @param thickness difference between the board side and subblock side (1 through 3)
   */
  public EqualSquareSubblockSumSequence(final int offset, final int sum, final int thickness) {
    super(offset);
    if (thickness < 1 || thickness > 3 || offset <= thickness) {
      throw new IllegalArgumentException();
    }
    mThickness = thickness;
    mN = offset - 1;
    mSum = sum;
    mIsSquare = new boolean[sum + 1];
    final Z[] choices = new Z[sum + 1];
    for (int k = 0; k <= sum; ++k) {
      final int root = (int) Math.sqrt(k);
      mIsSquare[k] = root * root == k;
      choices[k] = mIsSquare[k] ? Z.ONE : Z.ZERO;
      if (mIsSquare[k]) {
        mSquares.add(k);
      }
    }
    mAlphabet = Polynomial.create(choices);
    if (thickness > 1) {
      prepareCorners();
    }
  }

  private static final class CornerGroup {
    private final List<Integer> mTotals;
    private final Map<List<Integer>, Z> mDeltas;
    private final Map<List<Integer>, Map<List<Integer>, Z>> mMerges = new HashMap<>();

    private CornerGroup(final Map.Entry<List<Integer>, Map<List<Integer>, Z>> group) {
      mTotals = group.getKey();
      mDeltas = group.getValue();
    }

    private Map<List<Integer>, Z> extend(final List<Integer> previous) {
      return mMerges.computeIfAbsent(List.copyOf(previous), a -> {
        final Map<List<Integer>, Z> result = new HashMap<>();
        for (final Map.Entry<List<Integer>, Z> entry : mDeltas.entrySet()) {
          final List<Integer> combined = new ArrayList<>();
          for (int j = 0; j < a.size(); ++j) {
            combined.add(a.get(j) + entry.getKey().get(j));
          }
          Collections.sort(combined);
          result.merge(combined, entry.getValue(), Z::add);
        }
        return result;
      });
    }
  }

  private void rowOptions(final List<int[]> options, final int col, final int[] totals, final Integer[] delta,
                          final Map<List<Integer>, Map<List<Integer>, Z>> groups) {
    if (col == mThickness) {
      final List<Integer> key = List.of(totals[0], totals[1], totals[2], totals[3]);
      groups.computeIfAbsent(key, g -> new HashMap<>()).merge(List.of(delta), Z.ONE, Z::add);
    } else {
      for (final int[] corner : options) {
        if (corner[0] <= mSum - totals[0] && corner[1] <= mSum - totals[1]
            && corner[2] <= mSum - totals[2] && corner[3] <= mSum - totals[3]) {
          delta[col] = corner[1] - corner[0];
          for (int j = 0; j < totals.length; ++j) {
            totals[j] += corner[j];
          }
          rowOptions(options, col + 1, totals, delta, groups);
          for (int j = 0; j < totals.length; ++j) {
            totals[j] -= corner[j];
          }
        }
      }
    }
  }

  private void prepareCorners() {
    final List<int[]> options = new ArrayList<>();
    for (final int a : mSquares) {
      for (final int r : mSquares) {
        for (final int c : mSquares) {
          final long b = (long) r + c - a;
          if (b >= 0 && b <= mSum && mIsSquare[(int) b]) {
            options.add(new int[] {a, r, c, (int) b});
          }
        }
      }
    }
    final Map<List<Integer>, Map<List<Integer>, Z>> grouped = new HashMap<>();
    rowOptions(options, 0, new int[4], new Integer[mThickness], grouped);
    final List<CornerGroup> groups = new ArrayList<>();
    for (final Map.Entry<List<Integer>, Map<List<Integer>, Z>> group : grouped.entrySet()) {
      groups.add(new CornerGroup(group));
    }
    Map<List<Integer>, Z> current = Collections.singletonMap(Collections.nCopies(4 + mThickness, 0), Z.ONE);
    for (int row = 0; row < mThickness; ++row) {
      final boolean last = row + 1 == mThickness;
      final Map<List<Integer>, Z> next = new HashMap<>();
      for (final Map.Entry<List<Integer>, Z> entry : current.entrySet()) {
        final List<Integer> previous = entry.getKey();
        final List<Integer> oldColumns = previous.subList(4 + row, previous.size());
        for (final CornerGroup group : groups) {
          final List<Integer> t = group.mTotals;
          if (t.get(0) <= mSum - previous.get(0) && t.get(1) <= mSum - previous.get(1)
              && t.get(2) <= mSum - previous.get(2) && t.get(3) <= mSum - previous.get(3)) {
            final int tl = previous.get(0) + t.get(0);
            final List<Integer> rows = new ArrayList<>(previous.subList(4, 4 + row));
            rows.add(t.get(2) - t.get(0));
            Collections.sort(rows);
            long minimum = tl;
            for (final int d : rows) {
              minimum += Math.max(0, d);
            }
            if (minimum <= mSum) {
              for (final Map.Entry<List<Integer>, Z> extension : group.extend(oldColumns).entrySet()) {
                final List<Integer> columns = extension.getKey();
                final Z ways = entry.getValue().multiply(extension.getValue());
                if (last) {
                  long bound = minimum;
                  for (final int c : columns) {
                    bound += Math.max(0, c);
                  }
                  if (bound <= mSum) {
                    final List<Integer> key = new ArrayList<>(rows);
                    key.addAll(columns);
                    Collections.sort(key);
                    final Z[] weight = mCorners.computeIfAbsent(key, g -> zeroCoefficients());
                    weight[tl] = weight[tl].add(ways);
                  }
                } else {
                  // The order of earlier row differences and of columns is immaterial.
                  final List<Integer> key = new ArrayList<>(List.of(tl, previous.get(1) + t.get(1),
                    previous.get(2) + t.get(2), previous.get(3) + t.get(3)));
                  key.addAll(rows);
                  key.addAll(columns);
                  next.merge(key, ways, Z::add);
                }
              }
            }
          }
        }
      }
      current = next;
    }
  }

  private Z nextRows(final int[] row, final int remaining, final Map<List<Integer>, Z> cache) {
    if (remaining == 0) {
      return Z.ONE;
    }
    final List<Integer> key = new ArrayList<>(row.length + 1);
    key.add(remaining);
    for (final int cell : row) {
      key.add(cell);
    }
    final Z old = cache.get(key);
    if (old != null) {
      return old;
    }
    Z result = Z.ZERO;
    final int[] lower = new int[row.length];
    for (final int first : mSquares) {
      lower[0] = first;
      boolean valid = true;
      for (int c = 1; c < row.length; ++c) {
        final long v = (long) mSum - row[c - 1] - row[c] - lower[c - 1];
        if (v < 0 || !mIsSquare[(int) v]) {
          valid = false;
          break;
        }
        lower[c] = (int) v;
      }
      if (valid) {
        result = result.add(nextRows(lower, remaining - 1, cache));
      }
    }
    cache.put(key, result);
    return result;
  }

  private Z firstRow(final int[] row, final int col, final Map<List<Integer>, Z> cache) {
    if (col == row.length) {
      return nextRows(row, row.length - 1, cache);
    }
    Z result = Z.ZERO;
    for (final int v : mSquares) {
      if (col > 0 && v > mSum - row[col - 1]) {
        break;
      }
      row[col] = v;
      result = result.add(firstRow(row, col + 1, cache));
    }
    return result;
  }

  private Z[] zeroCoefficients() {
    final Z[] result = new Z[mSum + 1];
    Arrays.fill(result, Z.ZERO);
    return result;
  }

  private Polynomial<Z> paired(final Polynomial<Z> strip, final int delta) {
    final Z[] result = zeroCoefficients();
    for (int v = Math.max(0, delta); v <= mSum && v - delta <= mSum; ++v) {
      result[v] = strip.coeff(v).multiply(strip.coeff(v - delta));
    }
    return Polynomial.create(result);
  }

  private Polynomial<Z> series(final List<Integer> differences, final Polynomial<Z> core,
                               final Polynomial<Z> strip, final Map<List<Integer>, Polynomial<Z>> cache) {
    if (differences.isEmpty()) {
      return core;
    }
    final Polynomial<Z> previous = cache.get(differences);
    if (previous != null) {
      return previous;
    }
    final Polynomial<Z> result = RING.multiply(paired(strip, differences.get(0)),
      series(differences.subList(1, differences.size()), core, strip, cache), mSum);
    cache.put(differences, result);
    return result;
  }

  private Z balancedBoundary() {
    final int edge = mN - 2 * mThickness;
    final Polynomial<Z> strip = RING.pow(mAlphabet, edge, mSum);
    final Polynomial<Z> core = RING.pow(mAlphabet, (long) edge * edge, mSum);
    final Map<List<Integer>, Polynomial<Z>> cache = new HashMap<>();
    Z result = Z.ZERO;
    for (final Map.Entry<List<Integer>, Z[]> e : mCorners.entrySet()) {
      result = result.add(RING.multiply(Polynomial.create(e.getValue()), series(e.getKey(), core, strip, cache), mSum)
        .coeff(mSum));
    }
    return result;
  }

  @Override
  public Z next() {
    ++mN;
    if (mThickness > 1) {
      if (mN - mThickness == 1) {
        return mIsSquare[mSum] ? Z.ONE : Z.ZERO;
      }
      if (mN < 2 * mThickness) {
        // The only remaining overlap case is side five with 2x2 subblocks.
        return firstRow(new int[mN], 0, new HashMap<>());
      }
      return balancedBoundary();
    }
    final int edge = mN - 2;
    final Polynomial<Z> strip = RING.pow(mAlphabet, edge, mSum);
    final Polynomial<Z> inside = RING.pow(mAlphabet, (long) edge * edge, mSum);
    Z result = Z.ZERO;
    for (int center = 0; center <= mSum; ++center) {
      final Z interiors = inside.coeff(center);
      if (!interiors.isZero()) {
        final int budget = mSum - center;
        for (int top = 0; top <= budget; ++top) {
          final Z topWays = strip.coeff(top);
          if (!topWays.isZero()) {
            for (int bottom = 0; bottom <= top; ++bottom) {
              final Z bottomWays = strip.coeff(bottom);
              if (!bottomWays.isZero()) {
                // On either side, the two corners differ by top - bottom.
                Z side = Z.ZERO;
                for (final int corner : mSquares) {
                  if (corner > budget - top) {
                    break;
                  }
                  if (mIsSquare[corner + top - bottom]) {
                    side = side.add(strip.coeff(budget - top - corner));
                  }
                }
                final Z ways = interiors.multiply(topWays).multiply(bottomWays).multiply(side.square());
                result = result.add(top == bottom ? ways : ways.multiply2());
              }
            }
          }
        }
      }
    }
    return result;
  }
}
