package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A140982 If (a_n) is a sequence then let L(a_n)=(b_n) where b_n = a_n^2 - a_{n-1} a_{n+1}. The given sequence is the rows of the triangle obtained by computing L^2(binomial(n,k)).
 * @author Gregory Morse
 */
public class A140982 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A140982() {
    super(3, 2, 2, (n, k) -> {
      final Q value = new Q(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).square().multiply(2)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(1)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k).subtract(2))), Z.valueOf(n).subtract(1)
        .multiply(Z.valueOf(n).square()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
