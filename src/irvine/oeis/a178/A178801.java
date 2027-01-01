package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A178801 Write n! partition(n) times.
 * @author Gregory Morse
 */
public class A178801 extends Sequence0 {

  private int mN = -1;
  private Z mRemaining = Z.ZERO;

  @Override
  public Z next() {
    if (mRemaining.isZero()) {
      mRemaining = Functions.PARTITIONS.z(++mN);
    }
    mRemaining = mRemaining.subtract(1);
    return Functions.FACTORIAL.z(mN);
  }
}
