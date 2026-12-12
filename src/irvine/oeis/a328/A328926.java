package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A328926
 * @author Gregory Morse
 */
public class A328926 extends Sequence1 {
  private final A328925 mIndex = new A328925();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (mIndex.next().isOne()) {
        return Z.valueOf(mN);
      }
    }
  }
}
