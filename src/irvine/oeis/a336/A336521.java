package irvine.oeis.a336;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A336521 Square array T(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where T(n,k) is the coefficient of x^(k*n) in expansion of ( (1 + x)/(1 - x) )^n.
 * @author Gregory Morse
 */
public class A336521 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A336521() {
    super(new MemoryFunctionInt2<>() {
      @Override
      protected Z compute(final int n, final int k) {
        if (n == 0 || k == 0) {
          return Z.ONE;
        }
        final long d = (long) n * k;
        Z term = Binomial.binomial(n + d - 1, n - 1);
        Z sum = term;
        for (int j = 1; j <= n; ++j) {
          term = term.multiply(n - j + 1).multiply(d - j + 1).divide(Z.valueOf(j).multiply(n + d - j));
          sum = sum.add(term);
        }
        return sum;
      }
    });
  }
}
