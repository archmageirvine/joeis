package irvine.oeis.a394;

import java.util.Iterator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005282;

/**
 * A394212 Difference set of Mian-Chowla sequence in order of appearance.
 * @author Sean A. Irvine
 */
public class A394212 extends Sequence1 {

  private final A005282 mMianChowla = new A005282();
  private Iterator<Z> mTerms;
  private Z mLast;

  @Override
  public Z next() {
    while (true) {
      if (mTerms == null || !mTerms.hasNext()) {
        mLast = mMianChowla.next();
        mTerms = mMianChowla.iterator();
      }
      final Z d = mLast.subtract(mTerms.next());
      if (!d.isZero()) {
        return d;
      }
    }
  }
}
