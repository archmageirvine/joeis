package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403352 Decimal expansion of Sum_{k&gt;=2} floor(k/2) * zeta(k) / (k * 2^k).
 * @author Gregory Morse
 */
public class A403352 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403352() {
    super(0, CR.LOG2.add(CR.GAMMA).divide(4));
  }
}
