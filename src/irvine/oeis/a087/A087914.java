package irvine.oeis.a087;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087914 Numbers m such that A007947(m) = A007947(k) and A007947(m+1) = A007947(k+1), for some k &lt; m.
 * @author Sean A. Irvine
 */
public class A087914 extends Sequence1 {

  private final HashSet<String> mSeen = new HashSet<>();
  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final String key = Functions.RAD.l(++mN) + "," + Functions.RAD.l(mN + 1);
      if (!mSeen.add(key)) {
        return Z.valueOf(mN);
      }
    }
  }
}
