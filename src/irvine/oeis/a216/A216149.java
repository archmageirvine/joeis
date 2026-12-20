package irvine.oeis.a216;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A216149 Numbers k such that Sum_{j=1..k-1} (3*j)!/5^j is an integer.
 * @author Georg Fischer
 */
public class A216149 extends Sequence1 {

  private long mK = -1;
  private Z mDen = Z.ONE;
  private Z mResidue = Z.ZERO;

  @Override
  public Z next() {
    if (mK < 0) {
      mK = 0;
      return Z.ONE;
    }
    do {
      // Scale the previous partial sum to denominator 5^k before adding (3k)!.
      mDen = mDen.multiply(5);
      mResidue = mResidue.multiply(5).add(Functions.FACTORIAL.z(3 * ++mK)).mod(mDen);
    } while (!mResidue.isZero());
    return Z.valueOf(mK + 1);
  }
}
