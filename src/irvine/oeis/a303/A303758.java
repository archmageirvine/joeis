package irvine.oeis.a303;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002322;

/**
 * A303758
 * @author Gregory Morse
 */
public class A303758 extends Sequence1 {
  private final A002322 mLambda = new A002322();
  private final Map<Z, Long> mCounts = new HashMap<>();
  private boolean mFirst = true;

  @Override
  public Z next() {
    final Z value = mLambda.next();
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return Z.valueOf(mCounts.merge(value, 1L, Long::sum));
  }
}
