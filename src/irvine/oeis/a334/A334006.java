package irvine.oeis.a334;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A334006 Triangle read by rows: T(n,k) = (the number of nonnegative bases m &lt; n such that m^k == m (mod n))/(the number of nonnegative bases m &lt; n such that -m^k == m (mod n)) for nonnegative k &lt; n, n &gt;= 1.
 * @author Gregory Morse
 */
public class A334006 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A334006() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(), m -> Z.valueOf(m)
        .pow(k).mod(Z.valueOf(n)).equals(Z.valueOf(m)) ? Z.ONE : Z.ZERO), Integers.SINGLETON.sum(0,
        Z.valueOf(n).subtract(1).longValueExact(), m -> Z.valueOf(m).pow(k).negate()
        .mod(Z.valueOf(n)).equals(Z.valueOf(m)) ? Z.ONE : Z.ZERO));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
