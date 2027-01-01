package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A362996 Triangle read by rows. T(n, k) = numerator([x^k] R(n, n, x)), where R(n, k, x) = Sum_{u=0..k} ( Sum_{j=0..u} x^j * binomial(u, j) * (j + 1)^n ) / (u + 1).
 * @author Gregory Morse
 */
public class A362996 extends Triangle {

  private final boolean mNumerator;

  protected A362996(final boolean numerator) {
    mNumerator = numerator;
    hasRAM(false);
  }

  /** Construct the sequence. */
  public A362996() {
    this(true);
  }

  @Override
  protected Z compute(final int n, final int k) {
    Q sum = Q.ZERO;
    for (int u = k; u <= n; ++u) {
      sum = sum.add(new Q(Functions.BINOMIAL.z(u, k), u + 1));
    }
    final Q value = sum.multiply(Z.valueOf(k + 1).pow(n));
    return mNumerator ? value.num() : value.den();
  }
}
