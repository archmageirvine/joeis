package irvine.oeis.a134;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A134473 a(n) is the smallest positive integer such that Sum_{k=1..n} 1/a(k) &lt;= Product_{j=1..n} 1/(1 + 1/a(j)), for every positive integer n.
 * @author Gregory Morse
 */
public class A134473 extends Sequence1 {

  protected Q mSum = Q.ZERO;
  private Q mProduct = Q.ONE;

  @Override
  public Z next() {
    // (product - sum) * k >= 1 + sum + 1/k.
    final Q gap = mProduct.subtract(mSum);
    final Q rhs = mSum.add(Q.ONE);
    Z k = rhs.divide(gap).floor();
    do {
      k = k.add(1);
    } while (gap.multiply(k).compareTo(rhs.add(new Q(1, k))) < 0);
    mSum = mSum.add(new Q(1, k));
    mProduct = mProduct.multiply(k).divide(k.add(1));
    return k;
  }
}
