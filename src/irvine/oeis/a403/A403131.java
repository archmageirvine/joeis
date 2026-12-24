package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A403131 Indices k such that prime(k) + 5 is a square.
 * @author Sean A. Irvine
 */
public class A403131 extends A000040 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (super.next().add(5).isSquare()) {
        return Z.valueOf(mN);
      }
    }
  }
}
