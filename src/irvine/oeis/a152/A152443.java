package irvine.oeis.a152;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A152443 a(n) = the largest proper divisor of n that is coprime to d(n), where d(n) = the number of divisors of n.
 * @author Gregory Morse
 */
public class A152443 extends Sequence2 {

  private long mN = 1;

  /**
   * Find the largest divisor coprime to the divisor count.
   * @param n number
   * @param proper exclude the number itself
   * @return largest eligible divisor
   */
  static Z largest(final long n, final boolean proper) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    for (int k = d.length - (proper ? 2 : 1); k > 0; --k) {
      if (d[k].gcd(Z.valueOf(d.length)).isOne()) {
        return d[k];
      }
    }
    return Z.ONE;
  }

  @Override
  public Z next() {
    return largest(++mN, true);
  }
}
