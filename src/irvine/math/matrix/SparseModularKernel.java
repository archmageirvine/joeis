package irvine.math.matrix;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Kernels of sparse matrices over the residue rings modulo 3 and 4.
 * @author Gregory Morse
 */
public final class SparseModularKernel {

  /** One generator of a cyclic factor of the kernel. */
  public static final class Generator {
    private final int mOrder;
    private final int[] mEntries;

    private Generator(final int order, final int[] entries) {
      mOrder = order;
      mEntries = entries;
    }

    /**
     * The additive order of this generator.
     * @return the order
     */
    public int order() {
      return mOrder;
    }

    /**
     * A coordinate of the generator, divided by modulus/order.
     * @param column the coordinate
     * @return the reduced entry
     */
    public int entry(final int column) {
      return mEntries[column];
    }
  }

  private static final class Echelon {
    private final int mModulus;
    private final int[] mIndex;
    private final List<Integer> mColumns = new ArrayList<>();
    private final List<Map<Integer, Integer>> mRows = new ArrayList<>();
    private final List<Map<Integer, Integer>> mResidual = new ArrayList<>();

    private Echelon(final int width, final int modulus) {
      mModulus = modulus;
      mIndex = new int[width];
    }

    private void reduce(final Map<Integer, Integer> row) {
      while (true) {
        int first = Integer.MAX_VALUE;
        int column = -1;
        for (final int i : row.keySet()) {
          final int order = mIndex[i];
          if (order > 0 && order < first) {
            first = order;
            column = i;
          }
        }
        if (column < 0) {
          return;
        }
        final int scale = row.get(column);
        for (final Map.Entry<Integer, Integer> e : mRows.get(first - 1).entrySet()) {
          final int x = e.getKey();
          final int v = Math.floorMod(row.getOrDefault(x, 0) - scale * e.getValue(), mModulus);
          if (v == 0) {
            row.remove(x);
          } else {
            row.put(x, v);
          }
        }
      }
    }

    private void add(final Map<Integer, Integer> coefficients) {
      final Map<Integer, Integer> row = new HashMap<>(coefficients);
      reduce(row);
      int pivot = Integer.MAX_VALUE;
      for (final Map.Entry<Integer, Integer> e : row.entrySet()) {
        if (mModulus != 4 || (e.getValue() & 1) != 0) {
          pivot = Math.min(pivot, e.getKey());
        }
      }
      if (pivot != Integer.MAX_VALUE) {
        // Every unit modulo 2, 3 or 4 is its own inverse.
        final int unit = row.get(pivot);
        if (unit != 1) {
          row.replaceAll((i, coefficient) -> coefficient * unit % mModulus);
        }
        mRows.add(row);
        mColumns.add(pivot);
        mIndex[pivot] = mRows.size();
      } else if (!row.isEmpty()) {
        mResidual.add(row);
      }
    }

    private void lift(final int[] vector) {
      for (int i = mRows.size() - 1; i >= 0; --i) {
        int sum = 0;
        final int p = mColumns.get(i);
        for (final Map.Entry<Integer, Integer> e : mRows.get(i).entrySet()) {
          if (e.getKey() != p) {
            sum = (sum + e.getValue() * vector[e.getKey()]) % mModulus;
          }
        }
        vector[p] = (mModulus - sum) % mModulus;
      }
    }
  }

  private SparseModularKernel() {
  }

  /**
   * Decompose the matrix kernel into independent cyclic factors.
   * @param width number of columns
   * @param modulus 3 or 4
   * @param rows sparse rows with nonzero reduced coefficients
   * @return kernel generators of known additive orders
   */
  public static List<Generator> kernel(final int width, final int modulus, final Iterable<Map<Integer, Integer>> rows) {
    if (modulus != 3 && modulus != 4) {
      throw new IllegalArgumentException("Expected modulus 3 or 4");
    }
    final Echelon echelon = new Echelon(width, modulus);
    for (final Map<Integer, Integer> row : rows) {
      echelon.add(row);
    }
    final Echelon even = new Echelon(width, 2);
    if (modulus == 4) {
      for (final Map<Integer, Integer> residual : echelon.mResidual) {
        echelon.reduce(residual);
        residual.replaceAll((i, coefficient) -> coefficient / 2);
        even.add(residual);
      }
    }
    final List<Generator> generators = new ArrayList<>();
    for (int col = 0; col < width; ++col) {
      if (echelon.mIndex[col] == 0) {
        final boolean orderTwo = even.mIndex[col] != 0;
        final int[] entries = new int[width];
        entries[col] = orderTwo ? 2 : 1;
        if (!orderTwo) {
          even.lift(entries);
        }
        echelon.lift(entries);
        if (orderTwo) {
          for (int i = 0; i < width; ++i) {
            entries[i] /= 2;
          }
        }
        generators.add(new Generator(orderTwo ? 2 : modulus, entries));
      }
    }
    return generators;
  }
}
