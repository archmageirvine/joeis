package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403983 Decimal expansion of (3*e - e^(-1))/4.
 * @author Sean A. Irvine
 */
public class A403983 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403983() {
    super(1, CR.E.multiply(3).subtract(CR.E.inverse()).divide(4));
  }
}
