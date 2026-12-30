package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a324.A324124;

/**
 * A328884 Improved version of A002685; main diagonal of A324124.
 * @author Gregory Morse
 */
public class A328884 extends Sequence0 {

  private final A324124 mTable = new A324124();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mTable.get(mN, mN);
  }
}
