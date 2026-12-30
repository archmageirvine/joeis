package irvine.oeis.a259;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A259344 Array read by antidiagonals: number of inequivalent m X n (0,1)-matrices under permutation of rows and permutation and/or complementation of columns.
 * @author Gregory Morse
 */
public class A259344 extends UpperLeftTriangle {

  private final Map<Integer, Z[]> mRows = new HashMap<>();

  protected A259344(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A259344() {
    this(1);
  }

  // A column is a subset of the rows modulo complementation. A power
  // of the row permutation fixes both representatives of a pair, or
  // interchanges them (possible only if all its cycles are even).
  private static int exponent(final int[] p, final int d) {
    int cycles = 0;
    boolean odd = false;
    for (final int t : p) {
      final int g = Functions.GCD.i(t, d);
      cycles += g;
      odd |= ((t / g) & 1) != 0;
    }
    return odd ? cycles - 1 : cycles;
  }

  // Average the multiset transform of the column action over row cycle types.
  private static Z[] row(final int n, final int max) {
    final Z[] sum = new Z[max + 1];
    Arrays.fill(sum, Z.ZERO);
    final Z[] a = new Z[max + 1];
    a[0] = Z.ONE;
    final int[] e = new int[max + 1];
    final IntegerPartition part = new IntegerPartition(n);
    int[] p;
    while ((p = part.next()) != null) {
      final Z weight = IntegerPartition.permCount(p);
      for (int k = 1; k <= max; ++k) {
        e[k] = exponent(p, k);
        Z s = Z.ZERO;
        for (int j = 1; j <= k; ++j) {
          s = s.add(a[k - j].shiftLeft(e[j]));
        }
        a[k] = s.divide(k);
        sum[k] = sum[k].add(a[k].multiply(weight));
      }
    }
    final Z f = Functions.FACTORIAL.z(n);
    for (int k = 1; k <= max; ++k) {
      sum[k] = sum[k].divide(f);
    }
    return sum;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    if (n <= 1 || k == 0) {
      return Z.ONE;
    }
    if (k == 1) {
      return Z.valueOf(n / 2 + 1);
    }
    Z[] values = mRows.get(n);
    if (values == null || values.length <= k) {
      values = row(n, 2 * k);
      mRows.put(n, values);
    }
    return values[k];
  }
}
