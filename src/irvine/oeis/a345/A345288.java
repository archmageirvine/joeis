package irvine.oeis.a345;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A345288 Decimal expansion of Product_{p primes} sqrt(1 + 1/(4*p*(p-1))).
 * @author Gregory Morse
 */
public class A345288 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A345288() {
    super(1, SeriesEulerProduct.sum(k -> new Q(1, 2).subtract(new Q(1, Z.ONE.shiftLeft(k))).divide(k)).exp());
  }
}
