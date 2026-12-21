package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332326 Decimal expansion of the least positive zero of the 4th Maclaurin polynomial of cos x.
 * @author Gregory Morse
 */
public class A332326 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332326() {
    super(1, CR.SIX.subtract(CR.valueOf(12).sqrt()).sqrt());
  }
}
