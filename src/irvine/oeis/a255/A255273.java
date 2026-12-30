package irvine.oeis.a255;

import irvine.math.cr.CR;
import irvine.oeis.a094.A094090;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A255273 Decimal expansion of the maximum of Planck's radiation function, without its dimensionless coefficient 15/Pi^4.
 * @author Gregory Morse
 */
public class A255273 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A255273() {
    super(2, value(new A094090().getCR()));
  }

  private static CR value(final CR x) {
    return x.pow(5).divide(x.exp().subtract(1));
  }
}
