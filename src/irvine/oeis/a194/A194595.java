package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A194595 Triangle by rows T(n,k), showing the number of meanders with length (n+1)*3 and containing (k+1)*3 L's and (n-k)*3 R's, where L's and R's denote arcs of equal length and a central angle of 120 degrees which are positively or negatively oriented.
 * @author Gregory Morse
 */
public class A194595 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A194595() {
    super(0, 0, 0, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).pow(3).multiply(Z.valueOf(k).square().add(k)
        .add(1).add(Z.valueOf(n).square()).add(n).subtract(Z.valueOf(k).multiply(n))), Z.valueOf(k).add(1)
        .square());
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
