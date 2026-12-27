package irvine.oeis.a083;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A083281 Decimal expansion of h = Product_{p prime}(sqrt(p(p-1))*log(1/(1-1/p))).
 * @author Gregory Morse
 */
public class A083281 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A083281() {
    // The squared local factor is (1-x)*(log(1-x)/x)^2.
    super(0, SeriesEulerProduct.product(k -> Q.ONE.subtract(Functions.HARMONIC.q(k)).multiply(2).divide(k + 1).divide(k + 2)).sqrt());
  }
}
