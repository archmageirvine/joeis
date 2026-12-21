package irvine.oeis.a197;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A197653 Triangle by rows T(n,k), showing the number of meanders with length (n+1)*4 and containing (k+1)*4 Ls and (n-k)*4 Rs, where Ls and Rs denote arcs of equal length and a central angle of 90 degrees which are positively or negatively oriented.
 * @author Gregory Morse
 */
public class A197653 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A197653() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).pow(4).multiply(Z.valueOf(n).add(1))
        .multiply(Z.valueOf(n).pow(2).subtract(Z.valueOf(2).multiply(n).multiply(k)).add(1)
        .add(Z.valueOf(2).multiply(k)).add(Z.valueOf(k).pow(2).multiply(2))), Z.valueOf(1).add(k).pow(3));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
