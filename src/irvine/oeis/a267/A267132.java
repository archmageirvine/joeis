package irvine.oeis.a267;

import irvine.math.group.NilpotentMatrixCounts;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A267132 Unipotent n X n matrices over GF(2) that are squares of other such matrices.
 * @author Gregory Morse
 */
public class A267132 extends Sequence1 {

  private final NilpotentMatrixCounts mCounts = new NilpotentMatrixCounts(2);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounts.binarySquares(++mN);
  }
}
