package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197036 Decimal expansion of the Modified Bessel Function I of order 0 at 1.
 * @author Gregory Morse
 */
public class A197036 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197036() {
    super(CrFunctions.BESSEL_I0.cr(CR.ONE));
  }
}
