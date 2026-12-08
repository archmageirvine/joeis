package irvine.oeis.a116;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A116485 Number of permutations in S_n that avoid the pattern 12453 (or equivalently, 31245).
 * @author Gregory Morse
 */
public class A116485 extends Sequence0 {

  // First-coordinate quotient of the protected-tail kernel:
  // H. A. S. Ulfarsson, arXiv:2609.15642, equation (34) and Corollary 5.3.
  private final List<Z[][]> mKernel = new ArrayList<>();
  private final List<Z[]> mEmpty = new ArrayList<>();
  private int mN = -1;

  private static int row(final int grade, final int block, final int first) {
    return (block - 1) * (2 * grade - block + 2) / 2 + first;
  }

  private Z[] kernel(final int block, final int first, final int second) {
    final int grade = block + first + second;
    return mKernel.get(grade)[row(grade, block, first)];
  }

  private static void add(final Z[] sum, final Z[] term, final Z weight) {
    for (int k = 0; k < term.length; ++k) {
      if (!term[k].isZero()) {
        sum[k] = sum[k].add(weight.equals(Z.ONE) ? term[k] : term[k].multiply(weight));
      }
    }
  }

  private void buildKernel(final int grade) {
    final Z[][] rows = new Z[grade * (grade + 1) / 2][];
    for (int block = 1; block <= grade; ++block) {
      for (int a = 0; a <= grade - block; ++a) {
        final int q = grade - block - a;
        // After the first band is emptied, at least one of its letters
        // was consumed unless it was empty to begin with.
        final Z[] sum = new Z[a + q + (a == 0 ? 1 : 0)];
        Arrays.fill(sum, Z.ZERO);
        for (int h = 0; h < a; ++h) {
          add(sum, kernel(block, h, a + q - h - 1), Z.ONE);
        }
        for (int r = 0; r < q; ++r) {
          add(sum, kernel(block + q - r - 1, a, r), Z.ONE);
        }
        if (block == 1) {
          if (a == 0) {
            sum[q] = sum[q].add(1);
          }
        } else {
          add(sum, kernel(block - 1, a, q), Z.TWO);
        }
        for (int left = 1; left < block - 1; ++left) {
          final int right = block - 1 - left;
          for (int c = 0; c <= a; ++c) {
            final Z[] first = kernel(left, a - c, q);
            for (int m = 0; m < first.length; ++m) {
              if (!first[m].isZero()) {
                add(sum, kernel(right, c, m), first[m]);
              }
            }
          }
        }
        rows[row(grade, block, a)] = sum;
      }
    }
    mKernel.add(rows);
  }

  private Z[] buildEmpty(final int n) {
    final Z[] values = new Z[n + 1];
    final Z[] previous = mEmpty.get(n - 1);
    Z early = Z.ZERO;
    for (int a = 0; a <= n; ++a) {
      final int q = n - a;
      Z total = early;
      for (int r = 0; r < q; ++r) {
        final int block = q - r - 1;
        if (block == 0) {
          total = total.add(previous[a]);
        } else {
          for (int c = 0; c <= a; ++c) {
            final Z[] row = kernel(block, a - c, r);
            for (int m = 0; m < row.length; ++m) {
              if (!row[m].isZero()) {
                total = total.add(row[m].multiply(mEmpty.get(c + m)[c]));
              }
            }
          }
        }
      }
      values[a] = total;
      if (a < n) {
        early = early.add(previous[a]);
      }
    }
    return values;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      mEmpty.add(new Z[] {Z.ONE});
      return Z.ONE;
    }
    buildKernel(mN - 1);
    final Z[] values = buildEmpty(mN);
    mEmpty.add(values);
    return values[mN];
  }
}
