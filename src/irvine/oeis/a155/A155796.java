package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A155796 Triangle read by rows: first define the Narayana numbers: Y(n,m)=Binomial[n, m]*Binomial[n + 1, m + 1]/(n - m + 1); then t(n,m)=Sum[(-1)^j *Y(n + 1, j)*(k + 1 - j)^n, {j, 0, k + 1}].
 * @author Gregory Morse
 */
public class A155796 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A155796() {
    super(0, 1, 0, (n, k) -> {
      final Q value = Rationals.SINGLETON.sum(0, Z.valueOf(k).add(1).longValueExact(), j -> new Q(Z.NEG_ONE.pow(j))
        .multiply(new Q(Functions.BINOMIAL.z(Z.valueOf(n).add(1), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(1).add(1), Z.valueOf(j).add(1))), Z.valueOf(n)
        .add(1).subtract(j).add(1))).multiply(Z.valueOf(k).add(1).subtract(j).pow(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
