package irvine.oeis.a055;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A055532 Number of labeled order relations on n nodes in which longest chain has 3 nodes.
 * @author Gregory Morse
 */
public class A055532 extends AbstractSequence {

  private int mN = 2;
  private final Map<String, Z> mCache = new HashMap<>();

  /** Construct the sequence. */
  public A055532() {
    super(3);
  }

  // Enumerate the neighborhoods on the smallest side in sorted order.
  // Each vertex on the largest side may choose any independent set.
  private Z count(final int limit, final int[] rows, final int c, final int pos, final int min, final int run, final Z divisor) {
    if (pos == rows.length) {
      Z choices = Z.ZERO;
      for (int mask = 0; mask < limit; ++mask) {
        int free = 0;
        for (final int row : rows) {
          if ((mask & row) == 0) {
            ++free;
          }
        }
        choices = choices.add(Z.ONE.shiftLeft(free));
      }
      return choices.pow(c).multiply(Functions.FACTORIAL.z(pos).divide(divisor));
    }
    Z sum = Z.ZERO;
    for (int row = min; row < limit; ++row) {
      rows[pos] = row;
      final int len = row == min ? run + 1 : 1;
      sum = sum.add(count(limit, rows, c, pos + 1, row, len, divisor.multiply(len)));
    }
    return sum;
  }

  private Z triangleFree(final int a, final int b, final int c) {
    if (a > b) {
      return triangleFree(b, a, c);
    }
    if (b > c) {
      return triangleFree(a, c, b);
    }
    if (a == 0) {
      return Z.ONE.shiftLeft((long) b * c);
    }
    if (a >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    return mCache.computeIfAbsent(a + ":" + b + ":" + c, key -> count(1 << a, new int[b], c, 0, 0, 0, Z.ONE));
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    // Partition by height. Use edges for comparisons AB and BC, but for
    // incomparability on AC. Transitivity then forbids precisely triangles.
    for (int a = 1; a <= mN - 2; ++a) {
      for (int b = 1; b < mN - a; ++b) {
        final int c = mN - a - b;
        Z total = Z.ZERO;
        // Every point above level one needs a predecessor one level below.
        for (int j = 0; j <= b; ++j) {
          for (int k = 0; k <= c; ++k) {
            final long free = (long) (b - j) * k + (long) (c - k) * a;
            final Z t = triangleFree(a, j, k).shiftLeft(free).multiply(Binomial.binomial(b, j)).multiply(Binomial.binomial(c, k));
            total = total.signedAdd(((b + c - j - k) & 1) == 0, t);
          }
        }
        sum = sum.add(total.multiply(Binomial.binomial(mN, a)).multiply(Binomial.binomial(mN - a, b)));
      }
    }
    return sum;
  }
}
