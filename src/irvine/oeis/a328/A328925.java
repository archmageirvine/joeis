package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002322;
import irvine.oeis.a118.A118106;

/**
 * A328925
 * @author Gregory Morse
 */
public class A328925 extends Sequence1 {
  private final A002322 mLambda = new A002322();
  private final A118106 mPeriod = new A118106();

  @Override
  public Z next() {
    return mLambda.next().divide(mPeriod.next());
  }
}
