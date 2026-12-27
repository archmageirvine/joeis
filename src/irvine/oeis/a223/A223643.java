package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.BinaryUnimodalArrays;

/**
 * A223643 Number of nX7 0..1 arrays with rows, columns, diagonals and antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223643 extends Sequence1 {

  private final BinaryUnimodalArrays mCounter = new BinaryUnimodalArrays(BinaryUnimodalArrays.ROWS | BinaryUnimodalArrays.DIAGONALS | BinaryUnimodalArrays.ANTIDIAGONALS | BinaryUnimodalArrays.COLUMNS);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.count(++mN, 7);
  }
}
