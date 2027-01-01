package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A373174 E.g.f. F(x) satisfies F_{n}(0) = (-F_{n-1}(0) + Sum_{k=0..n-1} (F_{k}(0)*(-1)^(n-k+1)*binomial(n+1,k)))/n, with F_{0}(0) = -1, where F_{k}(x) is the k-th derivative of F(x).
 * @author Gregory Morse
 */
public class A373174 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // As in the PARI program, multiply the derivative at zero by n!.
    Q sum = Q.ZERO;
    Q weight = new Q(Functions.FACTORIAL.z(mN));
    for (int k = 1; k <= mN + 1; ++k) {
      sum = sum.signedAdd((k & 1) == 0, weight.multiply(Functions.STIRLING2.z(mN + 1, k)));
      weight = weight.multiply(Z.valueOf(k).pow(3).add(1)).divide((long) k * (k + 1));
    }
    assert sum.isInteger();
    return sum.num();
  }
}
