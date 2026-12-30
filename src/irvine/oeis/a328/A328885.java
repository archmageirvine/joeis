package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a324.A324124;

/**
 * A328885 Improved version of A002686; secondary main diagonal of A324124.
 * @author Gregory Morse
 */
public class A328885 extends Sequence1 {

  private final A324124 mTable = new A324124();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mTable.get(mN, mN - 1);
  }
}
