package irvine.oeis.a095;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095363 a(n) = (-1)^n*b(2n-1,2) where b(n,p) = Sum_{k=0..n} p^k*C(2*k,k)*C(n+k,n-k)*B(k) and B(k) = k-th Bernoulli number.
 * @author Gregory Morse
 */
public class A095363 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final int r = 2 * ++mN - 1;
    Q sum = Q.ZERO;
    for (int k = 0; k <= r; ++k) {
      sum = sum.add(Functions.BERNOULLI.q(k).multiply(Functions.BINOMIAL.z(2L * k, k).multiply(Functions.BINOMIAL.z(r + k, r - k)).shiftLeft(k)));
    }
    assert sum.isInteger();
    return (mN & 1) == 0 ? sum.num() : sum.num().negate();
  }
}
