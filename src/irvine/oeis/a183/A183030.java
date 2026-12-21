package irvine.oeis.a183;

import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A183030 Decimal expansion of Sum_{j&gt;=1} tau(j)/j^3 = zeta(3)^2.
 * @author Gregory Morse
 */
public class A183030 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A183030() {
    super(1, Zeta.zeta(3).square());
  }
}
