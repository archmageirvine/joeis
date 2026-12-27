package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A193267 The number 1 alternating with the numbers A006953/A002445 (which are integers).
 * @author Gregory Morse
 */
public class A193267 extends Sequence1 {

  private Z[] mRow = {Z.ONE};
  private int mN = 0;

  private void entringerRow() {
    final int n = mRow.length;
    final Z[] next = new Z[n + 1];
    next[0] = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      next[k] = next[k - 1].add(mRow[n - k]);
    }
    mRow = next;
  }

  @Override
  public Z next() {
    if ((++mN & 1) == 1) {
      return Z.ONE;
    }
    while (mRow.length < mN) {
      entringerRow();
    }
    // The final Entringer entry is the tangent number T_(n-1).
    // |B_n/n| = T_(n-1)/(2^n*(2^n-1)).
    final Z power = Z.ONE.shiftLeft(mN);
    final Z d = power.multiply(power.subtract(1));
    final Z denominator = d.divide(d.gcd(mRow[mN - 1]));
    return denominator.gcd(Z.valueOf(mN));
  }
}
