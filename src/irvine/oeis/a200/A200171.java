package irvine.oeis.a200;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A200171 Triangle, read by rows, such that row n equals the coefficients of x^(n^2+n-1+k) in F(x,n) for k = 1..n, where F(x,n) = (1 + x*F(x,n))*(1 + x^n/F(x,n)), for n&gt;=1.
 * @author Gregory Morse
 */
public class A200171 extends LambdaTriangle {

  // Solve the quadratic using the Catalan expansion about (1+x^(n+1))/(1-x).
  static Z entry(final long n, final long k) {
    final long degree = n * n + n - 1 + k;
    Z sum = Z.TWO;
    for (long j = 1; j * n <= degree; ++j) {
      // Extract from x^(nj) (1-x)^(j-1) / (1+x^(n+1))^(2j-1).
      final long d = degree - j * n;
      final long h = d / (n + 1);
      final long i = d % (n + 1);
      if (i < j) {
        final Z c = Functions.CATALAN.z(j - 1).multiply(Binomial.binomial(j - 1, i)).multiply(Binomial.binomial(2 * j + h - 2, h));
        sum = sum.signedAdd(((i + h + j) & 1) == 1, c);
      }
    }
    return sum;
  }

  /** Construct the sequence. */
  public A200171() {
    super(1, 1, 1, A200171::entry);
  }
}
