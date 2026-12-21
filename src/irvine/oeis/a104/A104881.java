package irvine.oeis.a104;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A104881 Triangle T(n,k) = Sum_{j=0..k} (n-k)^(k-j), read by rows.
 * @author Gregory Morse
 */
public class A104881 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A104881() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Z.valueOf(k).equals(Z.valueOf(n)) ? new Q(Z.valueOf(1)) : Rationals.SINGLETON.sum(0, k,
        j -> new Q(Z.valueOf(n).subtract(k)).pow(Z.valueOf(k).subtract(j).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
