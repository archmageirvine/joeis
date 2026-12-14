package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087772 Numbers n such that s=n^2 gives prime quadruples (30s+11, 30s+13, 30s+17, 30s+19).
 * @author Sean A. Irvine
 */
public class A087772 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final Z s = Z.valueOf(++mN).square();
      final Z t = s.multiply(30);
      if (t.add(11).isProbablePrime() && t.add(13).isProbablePrime() && t.add(17).isProbablePrime() && t.add(19).isProbablePrime()) {
        return Z.valueOf(mN);
      }
    }
  }
}
