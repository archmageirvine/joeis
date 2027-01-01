package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A232434 Limit of rows in triangle A232433 when read in reverse order.
 * @author Gregory Morse
 */
public class A232434 extends Sequence1 {

  private final A232433 mTriangle = new A232433();
  private int mN = 0;

  @Override
  public Z next() {
    // Only the leading shifted row contributes to the first n reversed terms thereafter.
    ++mN;
    return mTriangle.row(mN).coeff((mN - 1) * (mN - 2) / 2);
  }
}
