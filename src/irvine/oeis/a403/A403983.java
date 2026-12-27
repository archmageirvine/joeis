package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403983 allocated for Stefano Spezia.
 * @author Sean A. Irvine
 */
public class A403983 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403983() {
    super(1, CR.E.multiply(3).subtract(CR.E.inverse()).divide(4));
  }
}
