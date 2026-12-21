package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403356 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * (zeta(k) - 1) / k.
 * @author Gregory Morse
 */
public class A403356 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403356() {
    super(0, CR.GAMMA.multiply(2).add(CR.LOG2).divide(4));
  }
}
