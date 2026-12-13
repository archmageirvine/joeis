package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a328.A328925;

/**
 * A329062
 * @author Gregory Morse
 */
public class A329062 extends Sequence1 {
  private final A328925 mIndex = new A328925();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (!mIndex.next().isOne() && Functions.OMEGA.i(mN) > 1) {
        return Z.valueOf(mN);
      }
    }
  }
}
