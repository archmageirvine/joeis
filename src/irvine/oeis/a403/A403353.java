package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403353 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * (-1)^k * zeta(k) / 2^k.
 * @author Gregory Morse
 */
public class A403353 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403353() {
    super(0, CR.PI.square().subtract(4).divide(16));
  }
}
