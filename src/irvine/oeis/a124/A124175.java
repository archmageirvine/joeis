package irvine.oeis.a124;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A124175 Decimal expansion of Product_{primes p} ((p-1)/p)^(1/p).
 * @author Gregory Morse
 */
public class A124175 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A124175() {
    super(0, SeriesEulerProduct.sum(k -> new Q(-1, k - 1)).exp());
  }
}
