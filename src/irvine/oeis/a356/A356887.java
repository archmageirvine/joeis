package irvine.oeis.a356;

import irvine.math.group.MatrixPrimaryCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A356887 Number of n X n matrices over GF(2) whose characteristic polynomial is a single monic irreducible (prime) raised to some power.
 * @author Gregory Morse
 */
public class A356887 extends Sequence0 {

  private final MatrixPrimaryCounts mCounts = new MatrixPrimaryCounts(2, MatrixPrimaryCounts.Mode.ALL, 1, Integer.MAX_VALUE);
  private int mN = -1;

  @Override
  public Z next() {
    final Z[] row = mCounts.row(++mN);
    return mN == 0 ? Z.ONE : row[1];
  }
}
