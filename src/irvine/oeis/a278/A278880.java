package irvine.oeis.a278;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A278880 Triangle where g.f. S = S(x,m) satisfies: S = x/(G(-S^2)*G(-m*S^2)) such that G(x) = 1 + x*G(x)^2 is the g.f. of the Catalan numbers (A000108), as read by rows of coefficients T(n,k) of x^(2*n-1)*m^k in S(x,m) for n&gt;=1, k=0..n-1.
 * @author Gregory Morse
 */
public class A278880 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A278880() {
    super(1, 1, 0, (n, k) -> {
      final Q value = new Q(Z.valueOf(2).multiply(n).subtract(1), Z.valueOf(2).multiply(n).subtract(Z.valueOf(2)
        .multiply(k)).subtract(1).multiply(Z.valueOf(2).multiply(k).add(1)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n).subtract(k).subtract(2), Z.valueOf(k)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).add(k).subtract(1), Z.valueOf(n).subtract(k)
        .subtract(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
