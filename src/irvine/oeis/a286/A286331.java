package irvine.oeis.a286;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A286331 Triangle read by rows: T(n,k) is the number of n X n matrices of rank k over F_2.
 * @author Gregory Morse
 */
public class A286331 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A286331() {
    super(0, 0, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.product(0, Z.valueOf(k).subtract(1).longValueExact(),
        j -> new Q(Z.ONE.shiftLeft(n).subtract(Z.ONE.shiftLeft(j)).square(), Z.ONE.shiftLeft(k)
        .subtract(Z.ONE.shiftLeft(j))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
