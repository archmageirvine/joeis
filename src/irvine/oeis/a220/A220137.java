package irvine.oeis.a220;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A220137 Numerator of the fraction of Fibonacci numbers divisible by n.
 * @author Gregory Morse
 */
public class A220137 extends Sequence2 {

  private long mN = 1;

  protected Q nextFraction() {
    ++mN;
    Q res = new Q(1, mN);
    for (final Z p : Jaguar.factor(mN).toZArray()) {
      final Z square = p.square();
      res = res.multiply(new Q(square, square.subtract(1)));
    }
    if (mN % 20 == 0) {
      return res.divide(2);
    }
    return mN % 20 == 10 ? res.multiply(new Q(5, 4)) : res;
  }

  @Override
  public Z next() {
    return nextFraction().num();
  }
}
