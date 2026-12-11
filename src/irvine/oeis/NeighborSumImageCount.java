package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.matrix.SparseModularKernel;
import irvine.math.matrix.SparseModularKernel.Generator;
import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Counts the equality masks of a neighbor-sum map modulo 3 or 4.
 * @author Gregory Morse
 */
public final class NeighborSumImageCount {

  private static final class Syndromes {
    private final int[] mOrders;
    private final int[] mWeights;
    private final int mSize;

    private Syndromes(final List<Integer> coordinates, final List<Generator> kernel) {
      mOrders = new int[coordinates.size()];
      mWeights = new int[mOrders.length];
      int size = 1;
      for (int i = 0; i < mOrders.length; ++i) {
        mOrders[i] = kernel.get(coordinates.get(i)).order();
        mWeights[i] = size;
        size = size > Integer.MAX_VALUE / mOrders[i] ? 0 : size * mOrders[i];
      }
      mSize = size;
    }

    private int translate(final int s, final int column, final int k) {
      int result = 0;
      for (int i = 0; i < mOrders.length; ++i) {
        final int p = mOrders[i];
        final int w = mWeights[i];
        result += ((s / w % p + k * (column / w % p)) % p) * w;
      }
      return result;
    }

    private BitSet extendSpan(final BitSet span, final int column, final int modulus) {
      if (span == null || span.get(column)) {
        return span;
      }
      final BitSet extended = (BitSet) span.clone();
      for (int s = span.nextSetBit(0); s >= 0; s = span.nextSetBit(s + 1)) {
        for (int k = 1; k < modulus; ++k) {
          extended.set(translate(s, column, k));
        }
      }
      return extended;
    }

    private BitSet zeroSyndrome() {
      final BitSet start = new BitSet();
      start.set(0);
      return start;
    }

    private BitSet span(final List<Map.Entry<Integer, Integer>> columns, final int modulus) {
      BitSet span = zeroSyndrome();
      for (final Map.Entry<Integer, Integer> col : columns) {
        span = extendSpan(span, col.getKey(), modulus);
      }
      return span;
    }

    private Map<BitSet, Z> fold(final List<Map.Entry<Integer, Integer>> ordered, final BitSet external, final int modulus) {
      Map<BitSet, Z> states = new HashMap<>();
      states.put(zeroSyndrome(), Z.ONE);
      final BitSet[] future = new BitSet[ordered.size() + 1];
      future[ordered.size()] = external;
      for (int i = ordered.size() - 1; i >= 0; --i) {
        future[i] = extendSpan(future[i + 1], ordered.get(i).getKey(), modulus);
      }
      for (int i = 0; i < ordered.size(); ++i) {
        final Map.Entry<Integer, Integer> g = ordered.get(i);
        final int column = g.getKey();
        final int copies = g.getValue();
        final Z several = Z.ONE.shiftLeft(copies).subtract(copies + 1L);
        final BitSet after = future[i + 1];
        final Map<BitSet, Z> following = new HashMap<>();
        // Cache translations for small syndrome spaces. Larger spaces only
        // compute translations of syndromes actually reached.
        final int[][] plus = mSize <= 65536 ? new int[modulus - 1][mSize] : null;
        if (plus != null) {
          for (int j = 0; j < mSize; ++j) {
            for (int k = 1; k < modulus; ++k) {
              plus[k - 1][j] = translate(j, column, k);
            }
          }
        }
        for (final Map.Entry<BitSet, Z> state : states.entrySet()) {
          final BitSet old = state.getKey();
          if (after != null && old.equals(future[i])) {
            following.merge(after, state.getValue().shiftLeft(copies), Z::add);
            continue;
          }
          final BitSet none = (BitSet) old.clone();
          if (after != null) {
            none.and(after);
          }
          if (!none.isEmpty()) {
            following.merge(none, state.getValue(), Z::add);
          }
          final BitSet one = new BitSet();
          for (int j = old.nextSetBit(0); j >= 0; j = old.nextSetBit(j + 1)) {
            for (int k = 1; k < modulus; ++k) {
              final int s = plus == null ? translate(j, column, k) : plus[k - 1][j];
              if (after == null || after.get(s)) {
                one.set(s);
              }
            }
          }
          if (!one.isEmpty()) {
            following.merge(one, state.getValue().multiply(copies), Z::add);
          }
          if (!several.isZero()) {
            // Two or more nonzero coefficients yield all scalar multiples.
            final BitSet many = (BitSet) one.clone();
            many.or(none);
            if (!many.isEmpty()) {
              following.merge(many, state.getValue().multiply(several), Z::add);
            }
          }
        }
        states = following;
      }
      return states;
    }

    private long choices(final List<Map.Entry<Integer, Integer>> columns) {
      long choices = 1;
      for (final Map.Entry<Integer, Integer> col : columns) {
        choices *= col.getValue() == 1 ? 2 : 3;
        if (choices > 8192) {
          break;
        }
      }
      return choices;
    }

    private Z join(final Map<BitSet, Z> left, final Map<BitSet, Z> right, final int cells) {
      final BitSet[] keys = right.keySet().toArray(new BitSet[0]);
      if (cells <= 62) {
        final long[] weights = new long[keys.length];
        for (int j = 0; j < keys.length; ++j) {
          weights[j] = right.get(keys[j]).longValueExact();
        }
        long total = 0;
        for (final Map.Entry<BitSet, Z> a : left.entrySet()) {
          long compatible = 0;
          for (int j = 0; j < keys.length; ++j) {
            if (a.getKey().intersects(keys[j])) {
              compatible += weights[j];
            }
          }
          total += a.getValue().longValueExact() * compatible;
        }
        return Z.valueOf(total);
      }
      Z total = Z.ZERO;
      for (final Map.Entry<BitSet, Z> a : left.entrySet()) {
        Z compatible = Z.ZERO;
        for (final BitSet b : keys) {
          if (a.getKey().intersects(b)) {
            compatible = compatible.add(right.get(b));
          }
        }
        total = total.add(a.getValue().multiply(compatible));
      }
      return total;
    }

    private Z count(final List<Integer> coordinates, final List<Generator> kernel,
                    final List<Integer> columns, final int modulus) {
      final Map<Integer, Integer> groups = new LinkedHashMap<>();
      for (final int x : columns) {
        int encoded = 0;
        for (int i = 0; i < mOrders.length; ++i) {
          encoded += mWeights[i] * kernel.get(coordinates.get(i)).entry(x);
        }
        groups.merge(Math.min(encoded, translate(0, encoded, modulus - 1)), 1, Integer::sum);
      }
      final List<Map.Entry<Integer, Integer>> ordered = new ArrayList<>(groups.entrySet());
      if (mSize >= 256 && mSize <= 65536 && ordered.size() >= 8) {
        int middle = 0;
        long best = Long.MAX_VALUE;
        for (int k = 1; k < ordered.size(); ++k) {
          final long a = choices(ordered.subList(0, k));
          final long b = choices(ordered.subList(k, ordered.size()));
          if (a <= 8192 && b <= 8192 && a + b < best) {
            middle = k;
            best = a + b;
          }
        }
        if (middle > 0) {
          final List<Map.Entry<Integer, Integer>> left = ordered.subList(0, middle);
          final List<Map.Entry<Integer, Integer>> right = ordered.subList(middle, ordered.size());
          // Both syndrome sets are closed under negation. An intersection
          // means that the two half masks can be realized together.
          return join(fold(left, span(right, modulus), modulus), fold(right, span(left, modulus), modulus), columns.size());
        }
      }
      final Map<BitSet, Z> states = fold(ordered, mSize <= 262144 ? zeroSyndrome() : null, modulus);
      Z total = Z.ZERO;
      for (final Map.Entry<BitSet, Z> state : states.entrySet()) {
        if (state.getKey().get(0)) {
          total = total.add(state.getValue());
        }
      }
      return total;
    }
  }

  private NeighborSumImageCount() {
  }

  // For a two-column king strip over Z/4, let s be the parity of the
  // sum of the two inputs in a row. The two residues have common parity
  // s(prev)+s+s(next), and their difference is 2s. Given these parities,
  // adding 1 to one input and subtracting 1 from the other gives both
  // choices of the first residue. Thus a frontier needs only two parities.
  private static Z twoColumnKingly(final int rows) {
    Z[] counts = new Z[16];
    counts[3] = Z.ONE;
    for (int r = 0; r < rows; ++r) {
      final Z[] next = new Z[16];
      for (int state = 1; state < counts.length; ++state) {
        if (counts[state] != null) {
          final int[] output = new int[4];
          for (int pair = 0; pair < 4; ++pair) {
            if ((state & (1 << pair)) != 0) {
              for (int incoming = 0; incoming < (r + 1 == rows ? 1 : 2); ++incoming) {
                final int current = pair & 1;
                final int tail = 1 << (2 * current + incoming);
                if (((pair >> 1) ^ current ^ incoming) == 1) {
                  output[0] |= tail;
                } else if (current == 0) {
                  output[0] |= tail;
                  output[3] |= tail;
                } else {
                  output[1] |= tail;
                  output[2] |= tail;
                }
              }
            }
          }
          for (final int target : output) {
            if (target != 0) {
              next[target] = next[target] == null ? counts[state] : next[target].add(counts[state]);
            }
          }
        }
      }
      counts = next;
    }
    Z total = Z.ZERO;
    for (final Z count : counts) {
      if (count != null) {
        total = total.add(count);
      }
    }
    return total;
  }

  private static int root(final int[] parent, final int i) {
    int x = i;
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }

  private static List<Map<Integer, Integer>> equations(final int rows, final int cols, final Directions dirs, final int modulus) {
    final int size = Math.multiplyExact(rows, cols);
    final List<Map<Integer, Integer>> matrix = new ArrayList<>(size);
    for (int cell = 0; cell < size; ++cell) {
      final int r = cell / cols;
      final int c = cell % cols;
      final Map<Integer, Integer> row = new HashMap<>();
      row.put(cell, 1);
      for (int dr = -1; dr <= 1; ++dr) {
        for (int dc = -1; dc <= 1; ++dc) {
          final int y = r + dr;
          final int x = c + dc;
          if (y >= 0 && y < rows && x >= 0 && x < cols && dirs.includes(dr, dc)) {
            row.put(y * cols + x, modulus - 1);
          }
        }
      }
      matrix.add(row);
    }
    return matrix;
  }

  // Exact fallback if a syndrome space cannot be indexed by an int.
  private static Z enumerate(final List<Map<Integer, Integer>> matrix, final int modulus) {
    final int[] input = new int[matrix.size()];
    final Set<Z> masks = new HashSet<>();
    Z total = Z.ZERO;
    while (true) {
      Z mask = Z.ZERO;
      for (int i = 0; i < input.length; ++i) {
        int value = 0;
        for (final Map.Entry<Integer, Integer> e : matrix.get(i).entrySet()) {
          value = (value + e.getValue() * input[e.getKey()]) % modulus;
        }
        if (value == 0) {
          mask = mask.setBit(i);
        }
      }
      if (masks.add(mask)) {
        total = total.add(1);
      }
      int j = 0;
      while (j < input.length && ++input[j] == modulus) {
        input[j++] = 0;
      }
      if (j == input.length) {
        return total;
      }
    }
  }

  /**
   * Count masks of cells equal to the sum of their neighbors.
   * @param rows number of rows
   * @param cols number of columns
   * @param dirs neighbor directions
   * @param modulus 3 or 4
   * @return the number of equality masks
   */
  public static Z count(final int rows, final int cols, final Directions dirs, final int modulus) {
    if (cols > rows) {
      return count(cols, rows, dirs.transpose(), modulus);
    }
    if (cols == 2 && dirs == Directions.KING && modulus == 4) {
      return twoColumnKingly(rows);
    }
    final List<Map<Integer, Integer>> matrix = equations(rows, cols, dirs, modulus);
    // The image of this symmetric matrix is the annihilator of its kernel.
    final List<Generator> kernel = SparseModularKernel.kernel(matrix.size(), modulus, matrix);
    final int[] parent = new int[kernel.size()];
    for (int i = 0; i < parent.length; ++i) {
      parent[i] = i;
    }
    final int[] first = new int[matrix.size()];
    int trivial = 0;
    for (int x = 0; x < first.length; ++x) {
      int at = -1;
      for (int k = 0; k < parent.length; ++k) {
        if (kernel.get(k).entry(x) != 0) {
          if (at < 0) {
            at = k;
          } else {
            parent[root(parent, k)] = root(parent, at);
          }
        }
      }
      first[x] = at;
      if (at < 0) {
        ++trivial;
      }
    }
    final Map<Integer, List<Integer>> components = new HashMap<>();
    final Map<Integer, List<Integer>> columns = new HashMap<>();
    for (int i = 0; i < parent.length; ++i) {
      components.computeIfAbsent(root(parent, i), key -> new ArrayList<>()).add(i);
    }
    for (int x = 0; x < first.length; ++x) {
      if (first[x] >= 0) {
        columns.computeIfAbsent(root(parent, first[x]), key -> new ArrayList<>()).add(x);
      }
    }
    Z total = Z.ONE.shiftLeft(trivial);
    for (final Map.Entry<Integer, List<Integer>> block : components.entrySet()) {
      final List<Integer> coordinates = block.getValue();
      final Syndromes space = new Syndromes(coordinates, kernel);
      if (space.mSize == 0) {
        return enumerate(matrix, modulus);
      }
      total = total.multiply(space.count(coordinates, kernel, columns.get(block.getKey()), modulus));
    }
    return total;
  }
}
