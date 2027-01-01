package irvine.oeis.a330;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A330077 a(n) = numerator of Sum_{1 &lt;= i &lt; j &lt;= d(n)} 1/(d_j - d_i), sum over ordered pairs of divisors of n, where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A330077 extends Sequence1 {

  private long mN = 0;

  protected Q sum() {
    final Z[] d = Jaguar.factor(++mN).divisorsSorted();
    Q sum = Q.ZERO;
    for (int k = 1; k < d.length; ++k) {
      for (int i = 0; i < k; ++i) {
        sum = sum.add(new Q(Z.ONE, d[k].subtract(d[i])));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return sum().num();
  }
}
