package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196999 Decimal expansion of slope of the line y=mx which meets the curve y=sin(5x/2) orthogonally (as in A196998).
 * @author Gregory Morse
 */
public class A196999 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196999() {
    super(0, slope(new A196998().getCR()));
  }

  private static CR slope(final CR x) {
    return x.multiply(CR.FIVE.divide(2)).sin().divide(x);
  }
}
