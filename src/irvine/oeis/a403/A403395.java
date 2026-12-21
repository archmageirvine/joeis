package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403395 Number of sets of vertex-disjoint subgraphs of K_n, where each subgraph is connected and has one, two or three edges.
 * @author Sean A. Irvine
 */
public class A403395 extends Sequence0 {

  private Z mA = null;
  private Z mB = null;
  private Z mC = null;
  private Z mD = null;
  private long mN = 3;

  @Override
  public Z next() {
    if (mD == null) {
      if (mC == null) {
        if (mB == null) {
          if (mA == null) {
            mA = Z.ONE;
            return Z.ONE;
          }
          mB = Z.ONE;
          return Z.ONE;
        }
        mC = Z.TWO;
        return mC;
      }
      mD = Z.EIGHT;
      return mD;
    }
    ++mN;
    final Z t = mD
      .add(mC.multiply(mN - 1))
      .add(mB.multiply(mN - 1).multiply(mN - 2).multiply2())
      .add(mA.multiply(mN - 1).multiply(mN - 2).multiply(mN - 3).multiply(8).divide(3));
    mA = mB;
    mB = mC;
    mC = mD;
    mD = t;
    return t;
  }
}
