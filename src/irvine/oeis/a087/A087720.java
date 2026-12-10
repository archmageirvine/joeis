package irvine.oeis.a087;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005185;

/**
 * A087720 Repeated terms in A005185.
 * @author Sean A. Irvine
 */
public class A087720 extends Sequence1 {

  private final TreeSet<Z> mRes = new TreeSet<>();
  private final Sequence mS = new A005185();
  private Z mA = mS.next();
  private Z mPrev = Z.ZERO;

  @Override
  public Z next() {
    while (mRes.isEmpty() || mRes.first().multiply2().compareTo(mRes.last()) > 0) {
      final Z t = mA;
      mA = mS.next();
      if (t.equals(mA)) {
        do {
          mA = mS.next();
        } while (t.equals(mA));
        mRes.add(t);
      }
    }
    final Z t = mRes.pollFirst();
    if (t.compareTo(mPrev) <= 0) {
      throw new RuntimeException("An error occurred, " + t + " should have been output earlier");
    }
    mPrev = t;
    return t;
  }
}
