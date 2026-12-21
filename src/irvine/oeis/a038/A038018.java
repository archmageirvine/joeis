package irvine.oeis.a038;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;
import irvine.oeis.triangle.CompletedRowTriangle;

/**
 * A038018 Triangle read by rows: T(n,k) is the number of groupoids with n elements and k idempotents.
 * @author Gregory Morse
 */
public class A038018 extends CompletedRowTriangle {

  private final boolean mCommutative;

  /** Construct the sequence. */
  public A038018() {
    this(false);
  }

  /** Construct with an optional commutativity constraint. */
  protected A038018(final boolean commutative) {
    mCommutative = commutative;
  }

  // Images of a product orbit of length d must be fixed by the d-th power.
  private int fixed(final int[] p, final int d) {
    int count = 0;
    for (final int t : p) {
      if (d % t == 0) {
        count += t;
      }
    }
    return count;
  }

  @Override
  protected Z[] computeRow(final int n) {
    if (n == 0) {
      return new Z[] {Z.ONE};
    }
    final Z[] row = new Z[n + 1];
    Arrays.fill(row, Z.ZERO);
    final Z factorial = Functions.FACTORIAL.z(n);
    final IntegerPartition ip = new IntegerPartition(n);
    final int[] counts = new int[n + 1];
    int[] p;
    while ((p = ip.next()) != null) {
      IntegerPartition.toCountForm(p, counts);
      Z ways = factorial.divide(PartitionUtils.per(counts));
      final Z[] poly = new Z[n + 1];
      Arrays.fill(poly, Z.ZERO);
      poly[0] = Z.ONE;
      int degree = 0;
      for (int i = 0; i < p.length; ++i) {
        final int t = p[i];
        final int c = fixed(p, t);
        for (int j = 0; j < i; ++j) {
          final int g = Functions.GCD.i(t, p[j]);
          ways = ways.multiply(Z.valueOf(fixed(p, t / g * p[j])).pow(mCommutative ? g : 2 * g));
        }
        ways = ways.multiply(Z.valueOf(c).pow(mCommutative ? (t - 1) / 2 : t - 1));
        if (mCommutative && (t & 1) == 0) {
          ways = ways.multiply(fixed(p, t / 2));
        }
        // On the diagonal either all t elements are idempotents or none are.
        degree += t;
        for (int k = degree; k >= 0; --k) {
          poly[k] = poly[k].multiply(c - 1).add(k < t ? Z.ZERO : poly[k - t]);
        }
      }
      for (int k = 0; k <= n; ++k) {
        row[k] = row[k].add(poly[k].multiply(ways));
      }
    }
    for (int k = 0; k <= n; ++k) {
      row[k] = row[k].divide(factorial);
    }
    return row;
  }
}
