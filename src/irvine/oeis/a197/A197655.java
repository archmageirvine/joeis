package irvine.oeis.a197;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A197655 Triangle by rows T(n,k), showing the number of meanders with length (n+1)*6 and containing (k+1)*6 Ls and (n-k)*6 Rs, where Ls and Rs denote arcs of equal length and a central angle of 60 degrees which are positively or negatively oriented.
 * @author Gregory Morse
 */
public class A197655 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A197655() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(1).add(n).multiply(Z.valueOf(3).multiply(k).add(1).add(Z.valueOf(k).pow(2)
        .multiply(3)).subtract(n).subtract(Z.valueOf(3).multiply(k).multiply(n)).add(Z.valueOf(n)
        .pow(2))).multiply(Z.valueOf(1).add(k).add(Z.valueOf(k).pow(2)).add(n).subtract(Z.valueOf(k)
        .multiply(n)).add(Z.valueOf(n).pow(2))).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .pow(6)), Z.valueOf(1).add(k).pow(5));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
