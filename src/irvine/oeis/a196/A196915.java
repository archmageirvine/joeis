package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196915 Decimal expansion of the slope (negative) at the point of tangency of the curves y=1/(1+x^2) and y=c*cos(x), where c is given by A196914.
 * @author Gregory Morse
 */
public class A196915 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196915() {
    super(0, magnitude(A196914.abscissa()));
  }

  private static CR magnitude(final CR x) {
    return x.multiply(2).divide(x.square().add(1).square());
  }
}
