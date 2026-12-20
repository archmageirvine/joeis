package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A020904 Positions of 2 in A020903; complement of A191777.
 * @author Sean A. Irvine
 */
public class A020904 extends Sequence1 {

  private final A020903 mSource = new A020903();

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (Z.TWO.equals(mSource.next())) {
        return Z.valueOf(mN);
      }
    }
  }
}
