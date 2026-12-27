package irvine.oeis.a072;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A072332 Largest eigenvalue, rounded to the nearest integer, of a rank n matrix of 1..n^2 filled successively along antidiagonals (A069480).
 * @author Gregory Morse
 */
public class A072332 extends Sequence1 {

  private int mN = 0;

  protected long entry(final int n, final int i, final int j) {
    final long k = i + j;
    final long r = 2L * n - 2 - k;
    return k < n ? k * (k + 1) / 2 + i + 1 : (long) n * n - r * (r + 1) / 2 - (n - 1 - i);
  }

  @Override
  public Z next() {
    ++mN;
    Z[] x = new Z[mN];
    Arrays.fill(x, Z.ONE);
    while (true) {
      // By Collatz-Wielandt, the Perron root lies between the extreme ratios (Ax)_i / x_i.
      // An eigenvalue of an integer matrix cannot be a strict half-integer.
      final Z[] y = new Z[mN];
      Z rounded = null;
      boolean agree = true;
      for (int i = 0; i < mN; ++i) {
        Z sum = Z.ZERO;
        for (int j = 0; j < mN; ++j) {
          sum = sum.add(x[j].multiply(entry(mN, i, j)));
        }
        y[i] = sum;
        final Z value = sum.add(x[i].divide2()).divide(x[i]);
        agree &= rounded == null || value.equals(rounded);
        rounded = value;
      }
      if (agree) {
        return rounded;
      }
      x = y;
    }
  }
}
