package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A174859 A triangle sequence of polynomial coefficients:p(x,n)=Sum[Binomial[n, k]*(-x)^k*Sum[StirlingS2[n, m]*x^m, {m, 0, n - k}], {k, 0, n}].
 * @author Gregory Morse
 */
public class A174859 extends LambdaTriangle {

  protected A174859(final boolean eulerian) {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        final Z weight = eulerian ? Functions.EULERIAN1.z(n + 1, j) : Binomial.binomial(n, j);
        sum = sum.signedAdd((j & 1) == 0, weight.multiply(Functions.STIRLING2.z(n, k - j)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A174859() {
    this(false);
  }
}
