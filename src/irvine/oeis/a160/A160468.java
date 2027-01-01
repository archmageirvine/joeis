package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a083.A083061;

/**
 * A160468 Triangle of polynomial coefficients related to the o.g.f.s of the RES1 polynomials.
 * @author Gregory Morse
 */
public class A160468 extends Sequence1 {

  private final A083061 mT = new A083061();
  private Z[] mRow;
  private int mK = 0;

  @Override
  public Z next() {
    if (mRow == null) {
      mRow = new Z[0];
      return Z.ONE;
    }
    if (mK == mRow.length) {
      final int n = mRow.length + 1;
      mRow = new Z[n];
      mK = 0;
      final Z[] c = new Z[n];
      for (int i = 0; i < n; ++i) {
        c[i] = mT.next();
      }
      // Clear powers of (1-z) to put the Eulerian polynomials over a common denominator.
      int shift = n + 1;
      for (int k = 0; k < n; ++k) {
        Z sum = Z.ZERO;
        for (int i = 0; i <= k; ++i) {
          for (int j = i; j <= n - 1 - k + i; ++j) {
            final Z term = c[j].multiply(Functions.EULERIAN1.z(j + 1, i)).multiply(Functions.BINOMIAL.z(n - 1 - j, k - i));
            sum = ((k - i) & 1) == 0 ? sum.add(term) : sum.subtract(term);
          }
        }
        mRow[k] = sum;
        if (!sum.isZero()) {
          shift = Math.min(shift, sum.getLowestSetBit());
        }
      }
      for (int k = 0; k < n; ++k) {
        mRow[k] = mRow[k].shiftRight(shift);
      }
    }
    return mRow[mK++];
  }
}
