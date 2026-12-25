package irvine.oeis.a373;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A373889 Square array read by ascending antidiagonals: T(k,n) is the cardinality of {(E is a proper finite subset of the natural numbers) such that E = {} or w_k(E) &lt; min(E) &lt;= max(E) &lt;= n}, where w_k(E) = Sum_{i in E, i &lt;&gt; k} 1, with n, k &gt;= 1.
 * @author Gregory Morse
 */
public class A373889 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A373889() {
    super(1, new MemoryFunctionInt2<Z>() {
      @Override
      protected Z compute(final int n, final int k) {
        Z sum = Z.ONE;
        for (int r = 1; r <= n; ++r) {
          // Excluding k, a set of size r must begin above r.
          final int allowed = n - r - (k > r && k <= n ? 1 : 0);
          if (allowed >= r) {
            sum = sum.add(Binomial.binomial(allowed, r));
          }
          // Including k, it must begin at or above r.
          if (k >= r && k <= n && n - r >= r - 1) {
            sum = sum.add(Binomial.binomial(n - r, r - 1));
          }
        }
        return sum;
      }
    });
  }
}
