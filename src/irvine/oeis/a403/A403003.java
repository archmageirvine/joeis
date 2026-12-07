package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403003 allocated for James Baker.
 * @author Sean A. Irvine
 */
public class A403003 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403003() {
    super(1, CR.TWO.divide(CR.TWO.pow(Q.ONE_THIRD).subtract(1).multiply(3)));
  }
}

