package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.a096.A096067;

/**
 * A186771 Numbers m such that A186711(m) = 1.
 * @author Gregory Morse
 */
public class A186771 extends A096067 {

  private Z mRank = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      final Z rank = mRank;
      final Z gap = super.next();
      mRank = mRank.add(gap).add(1);
      if (gap.isZero()) {
        return rank;
      }
    }
  }
}
