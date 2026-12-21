package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A390243 Decimal expansion of Sum_{k&gt;=0} (-1)^k/Catalan(k).
 * @author Gregory Morse
 */
public class A390243 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A390243() {
    super(0, CR.valueOf(14).subtract(CR.PHI.log().multiply(24).divide(CR.FIVE.sqrt())).divide(25));
  }
}
