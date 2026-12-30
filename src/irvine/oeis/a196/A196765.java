package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196765 Decimal expansion of the positive number c for which the curve y=c/x is tangent to the curve y=sin(x), and 0 &lt; x &lt; 2*Pi.
 * @author Gregory Morse
 */
public class A196765 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196765() {
    super(1, value(new A196504().getCR()));
  }

  private static CR value(final CR x) {
    return x.multiply(x.sin());
  }
}
