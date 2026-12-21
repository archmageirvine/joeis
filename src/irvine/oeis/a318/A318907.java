package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a006.A006666;
import irvine.oeis.a006.A006667;

/**
 * A318907 Numbers m such that A006666(m)/A006667(m) is an integer.
 * @author Gregory Morse
 */
public class A318907 extends Sequence1 {

  private final A006666 mHalves = new A006666();
  private final A006667 mTriples = new A006667();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z h = mHalves.next();
      final Z t = mTriples.next();
      if (!t.isZero() && h.mod(t).isZero()) {
        return Z.valueOf(mN);
      }
    }
  }
}
