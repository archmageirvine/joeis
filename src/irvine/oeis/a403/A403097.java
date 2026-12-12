package irvine.oeis.a403;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a008.A008846;

/**
 * A403097 a(n) is the first hypotenuse k of a primitive Pythagorean triangle such that the sum of the 4*n-3 consecutive such hypotenuses starting with k is the square of a prime.
 * @author Sean A. Irvine
 */
public class A403097 extends Sequence1 {

  private final DirectSequence mA = DirectSequence.create(new A008846());
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long j = 0;
    while (true) {
      ++j;
      final Z sum = Integers.SINGLETON.sum(j, 4 * mN - 4 + j, k -> mA.a(k));
      final Z[] s = sum.sqrtAndRemainder();
      if (s[1].isZero() && s[0].isProbablePrime()) {
        return mA.a(j);
      }
    }
  }
}
