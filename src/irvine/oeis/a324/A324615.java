package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A324615 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} x^n / A(x)^(n+1) * Product_{k=1..n} (1 + k*x).
 * @author Gregory Morse
 */
public class A324615 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A324615() {
    super(1, false, Q::new, (k, a) -> {
      // Coefficients of (1+x)...(1+kx) are unsigned Stirling numbers.
      final Q[] product = new Q[k.intValue() + 1];
      for (int j = 0; j < product.length; ++j) {
        product[j] = new Q(Functions.STIRLING1.z(k + 1, k + 1 - j).abs());
      }
      return SQ.multiply(SQ.create(product), SQ.pow(a, -k));
    });
  }
}
