package irvine.oeis.a134;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A134411 a(n) is the smallest positive integer such that the numerator of (Sum_{k=1..n} 1/a(k)) is prime (or 1).
 * @author Gregory Morse
 */
public class A134411 extends Sequence1 {

  protected Q mSum = Q.ZERO;

  @Override
  public Z next() {
    long k = 0;
    while (true) {
      final Q sum = mSum.add(new Q(1, ++k));
      if (sum.num().isOne() || sum.num().isProbablePrime()) {
        mSum = sum;
        return Z.valueOf(k);
      }
    }
  }
}
