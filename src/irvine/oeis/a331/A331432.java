package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A331432 Triangle T(n,k) (n &gt;= k &gt;= 0) read by rows: T(n,0) = (1+(-1)^n)/2; for k&gt;=1, set T(0,k) = 0, S(n,k) = binomial(n,k)*binomial(n+k+1,k), and for n&gt;=1, T(n,k) = S(n,k)-T(n-1,k).
 * @author Gregory Morse
 */
public class A331432 extends Triangle {

  /** Construct the sequence. */
  public A331432() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    final Q value = (Z.valueOf(n)
      .compareTo(Z.valueOf(0)) < 0) ? new Q(Z.valueOf(0)) : (Z.valueOf(k).equals(Z.valueOf(0)) ? new Q(Z.NEG_ONE.pow(n).add(1), 2) : new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k).add(1), Z.valueOf(k))).subtract(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)))));
    if (!value.isInteger()) {
      throw new ArithmeticException("Nonintegral triangle value");
    }
    return value.num();
  }
}
