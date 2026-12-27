package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.BinaryUnimodalArrays;

/**
 * A223674 Number of 7Xn 0..1 arrays with rows, diagonals and antidiagonals unimodal.
 * @author Gregory Morse
 */
public class A223674 extends Sequence1 {

  private final BinaryUnimodalArrays mCounter = new BinaryUnimodalArrays(BinaryUnimodalArrays.ROWS | BinaryUnimodalArrays.DIAGONALS | BinaryUnimodalArrays.ANTIDIAGONALS);
  private int mN = 0;

  @Override
  public Z next() {
    return mCounter.count(7, ++mN);
  }
}
