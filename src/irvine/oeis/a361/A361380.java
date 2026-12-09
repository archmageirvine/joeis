package irvine.oeis.a361;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A361380 Sum over the j-th term of the (n-j)-th inverse binomial transform of the Bell numbers (A000110) for all j in [n].
 * in [n].
 * @author Gregory Morse
 */
public class A361380 extends Sequence0 {

  /** Construct the sequence. */
  public A361380() {
    super();
  }

  private Z[] mSums = {};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mSums.length) {
      final int limit = Math.max(mN, 2 * mSums.length);
      mSums = new Z[limit + 1];
      final Z[] row = new Z[limit + 1];
      final Z[] bell = new Z[limit + 1];
      bell[0] = Z.ONE;
      Arrays.fill(mSums, Z.ONE);
      Arrays.fill(row, Z.ONE);
      // The shifted Bell polynomials obey B_(j+1)(x) = x*B_j(x) + B_j(x+1).
      // row[k] is the current B_j(-k); visit k descending to preserve the previous row.
      for (int j = 1; j <= limit; ++j) {
        Z previous = bell[0];
        bell[0] = bell[j - 1];
        for (int i = 1; i <= j; ++i) {
          final Z old = bell[i];
          bell[i] = bell[i - 1].add(previous);
          previous = old;
        }
        for (int k = limit - j; k >= 1; --k) {
          row[k] = row[k].multiply(-k).add(row[k - 1]);
          mSums[j + k] = mSums[j + k].add(row[k]);
        }
        row[0] = bell[0];
        mSums[j] = mSums[j].add(row[0]);
      }
    }
    return mSums[mN];
  }
}
