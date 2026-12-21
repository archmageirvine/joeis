package irvine.oeis.a273;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A273841 Decimal expansion the Bessel moment c(4,3) = Integral_{0..inf} x^3 K_0(x)^4 dx, where K_0 is the modified Bessel function of the second kind.
 * @author Gregory Morse
 */
public class A273841 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A273841() {
    super(0, Zeta.zeta(3).multiply(7).divide(32).subtract(CR.THREE.divide(16)));
  }
}
