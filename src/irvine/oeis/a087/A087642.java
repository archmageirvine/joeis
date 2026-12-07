package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003285;

/**
 * A087642 Sequence of squarefree n such that Q(sqrt(n)) has no element with a fully periodical continued fraction of period 1.
 * @author Sean A. Irvine
 */
public class A087642 extends Sequence1 {

  private final DirectSequence mPeriodLength = new A003285();
  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (Predicates.SQUARE_FREE.is(mN) && mPeriodLength.a(mN).isEven()) {
        return Z.valueOf(mN);
      }
    }
  }
}
