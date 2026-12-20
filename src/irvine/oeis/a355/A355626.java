package irvine.oeis.a355;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A355626 a(n) is the number of tuples (t_1, ..., t_n) with integers 2 &lt;= t_1 &lt;= ... &lt;= t_n such that Product_{i = 1..n} (3 + 1/t_i) is an integer.
 * @author Georg Fischer
 */
public class A355626 extends Sequence1 {

  private int mN = 0;

  // With r factors left the target exceeds 3^r, and is at most (3+1/t)^r.
  private Z count(final int r, final Q target, final Z min) {
    final Z a = target.num();
    final Z b = target.den();
    final Z delta = a.subtract(b.multiply(Z.THREE.pow(r)));
    if (r == 1) {
      final Z[] t = b.divideAndRemainder(delta);
      return t[1].isZero() && t[0].compareTo(min) >= 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    if (r == 2) {
      // (delta*u - 3*b)(delta*v - 3*b) = a*b, with min <= u <= v.
      final Z product = a.multiply(b);
      final Z shift = b.multiply(3);
      final Z lower = delta.multiply(min).subtract(shift);
      for (final Z d : Jaguar.factor(product).divisors()) {
        if (d.compareTo(lower) >= 0 && d.square().compareTo(product) <= 0
          && d.add(shift).mod(delta).isZero() && product.divide(d).add(shift).mod(delta).isZero()) {
          sum = sum.add(1);
        }
      }
      return sum;
    }
    Z t = b.multiply(Z.THREE.pow(r - 1)).divide(delta).add(1).max(min);
    while (true) {
      final Z p = t.multiply(3).add(1);
      if (p.pow(r).multiply(b).compareTo(t.pow(r).multiply(a)) < 0) {
        return sum;
      }
      sum = sum.add(count(r - 1, new Q(a.multiply(t), b.multiply(p)), t));
      t = t.add(1);
    }
  }

  /**
   * Largest product to consider.
   * @param n number of factors
   * @return upper bound
   */
  protected Z upper(final int n) {
    return Z.SEVEN.pow(n).shiftRight(n);
  }

  @Override
  public Z next() {
    final Z limit = upper(++mN);
    Z sum = Z.ZERO;
    for (Z k = Z.THREE.pow(mN).add(1); k.compareTo(limit) <= 0; k = k.add(1)) {
      sum = sum.add(count(mN, new Q(k), Z.TWO));
    }
    return sum;
  }
}
