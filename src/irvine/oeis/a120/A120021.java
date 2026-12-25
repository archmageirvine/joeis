package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120021 Coefficients of x^n in the (n+1)-th self-composition of the g.f. of A120010: a(n) = [x^n] { (1-sqrt(1-4*x))/2 o x/(1-(n+1)*x) o (x-x^2) } for n&gt;=1.
 * @author Gregory Morse
 */
public class A120021 extends LambdaSequence {

  /** Construct the sequence. */
  public A120021() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (long j = 1; j <= n; ++j) {
        Z inner = Z.ZERO;
        for (long i = 1; i <= j; ++i) {
          final Z term = Z.valueOf(n + 1).pow(i - 1).multiply(Binomial.binomial(n - j + i, j - i)).multiply(Binomial.binomial(n - j + i - 1, i - 1));
          inner = ((j - i) & 1) == 0 ? inner.add(term) : inner.subtract(term);
        }
        sum = sum.add(Functions.CATALAN.z(n - j).multiply(inner));
      }
      return sum;
    });
  }
}
