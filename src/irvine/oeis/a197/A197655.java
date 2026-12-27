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
      final Q value = new Q(Z.ONE.add(n).multiply(Z.THREE.multiply(k).add(1).add(Z.valueOf(k).square()
        .multiply(3)).subtract(n).subtract(Z.THREE.multiply(k).multiply(n)).add(Z.valueOf(n)
        .square())).multiply(Z.ONE.add(k).add(Z.valueOf(k).square()).add(n).subtract(Z.valueOf(k)
        .multiply(n)).add(Z.valueOf(n).square())).multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .pow(6)), Z.ONE.add(k).pow(5));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
