package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002083;

/**
 * A030625 n(n+Z(n)), where Z( ) is the Narayana-Zidek-Capell sequence (A002083).
 * @author Sean A. Irvine
 */
public class A030625 extends Sequence0 {

  private final A002083 mSource = new A002083();
  private int mIndex = 0;

  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    ++mIndex;
    return mSource.next().add(mIndex).multiply(mIndex);
  }
}
