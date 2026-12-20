package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230308 Numbers k &gt;= 2 such that the sum over the k-th powers of all Gaussian integers in the k X k base square in the first quadrant is == 0 (mod k).
 * @author Gregory Morse
 */
public class A230308 extends Sequence1 {

  private Z mN = Z.ONE;

  @Override
  public Z next() {
    do {
      mN = mN.add(1);
    } while (!A230761.vanishes(mN));
    return mN;
  }
}
