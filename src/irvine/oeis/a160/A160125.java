package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a168.A168131;

/**
 * A160125 Number of squares and rectangles that are created at the n-th stage in the toothpick structure (see A139250).
 * @author Gregory Morse
 */
public class A160125 extends Sequence1 {

  private final A168131 mCorner = new A168131();
  private long mN = 0;

  @Override
  public Z next() {
    if (++mN <= 4) {
      return mN <= 2 ? Z.ZERO : Z.TWO;
    }
    final long power = Long.highestOneBit(mN);
    final long i = mN - power;
    return i == 0 ? Z.valueOf(power - 2)
      : mCorner.a(i).multiply(4).add(i == power - 1 ? 2 : 0);
  }
}
