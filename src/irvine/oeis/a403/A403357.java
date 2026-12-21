package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403357 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * (zeta(k) - 1) / (k * 2^k).
 * @author Gregory Morse
 */
public class A403357 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403357() {
    super(0, CR.GAMMA.add(CR.SIX.log()).subtract(2).divide(4));
  }
}
