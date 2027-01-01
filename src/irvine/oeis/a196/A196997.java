package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196997 Decimal expansion of m, 0 &lt; m &lt; 1, where y=m*x is the line through (0,0) which meets the curve y=sin(3*x) orthogonally at a point (x,y) satisfying 0 &lt; x &lt; 2*Pi.
 * @author Gregory Morse
 */
public class A196997 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196997() {
    super(0, slope(new A196996().getCR()));
  }

  private static CR slope(final CR x) {
    return x.multiply(3).sin().divide(x);
  }
}
