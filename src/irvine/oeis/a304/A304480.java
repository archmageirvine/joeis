package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a258.A258781;

/**
 * A304480 a(n) is the least m such that lambda(k) &gt;= n for all k &gt;= m where lambda is A002322, the Carmichael lambda function.
 * @author Gregory Morse
 */
public class A304480 extends Sequence1 {
  private final A258781 mMaxima = new A258781();
  private Z mPrevious = Z.ZERO;

  @Override
  public Z next() {
    final Z result = mPrevious.add(1);
    mPrevious = mMaxima.next();
    return result;
  }
}
