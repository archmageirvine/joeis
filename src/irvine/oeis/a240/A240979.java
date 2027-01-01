package irvine.oeis.a240;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A240979 Sum of unitary anti-divisors of n.
 * @author Gregory Morse
 */
public class A240979 extends Sequence1 {

  private long mN;

  /**
   * Return the anti-divisors of a positive integer.
   * @param n number
   * @return anti-divisors
   */
  public static List<Z> antiDivisors(final long n) {
    final List<Z> res = new ArrayList<>();
    for (int k = -1; k <= 1; ++k) {
      for (final Z d : Jaguar.factor(2 * n + k).divisors()) {
        if (d.longValue() < n && n % d.longValue() != 0) {
          res.add(d);
        }
      }
    }
    return res;
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : antiDivisors(++mN)) {
      if (d.gcd(Z.valueOf(mN)).isOne()) {
        sum = sum.add(d);
      }
    }
    return sum;
  }
}
