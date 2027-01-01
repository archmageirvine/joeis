package irvine.oeis.a345;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A345295 Decimal expansion of Product_{p primes} (1 - 1/p)*(1 + (1 - 1/p^2)*Sum_{k&gt;=1} 1/(p^k + p^(-k-1))).
 * @author Gregory Morse
 */
public class A345295 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A345295() {
    super(0, SeriesEulerProduct.product(k -> new Q(A345294.coeff(k) - A345294.coeff(k - 1)
      - A345294.coeff(k - 2) + A345294.coeff(k - 3))));
  }
}
