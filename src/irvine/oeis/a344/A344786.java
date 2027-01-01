package irvine.oeis.a344;

import irvine.math.cr.CR;
import irvine.oeis.a124.A124175;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A344786 Decimal expansion of (1/e) * Product_{p prime} (1 - 1/p)^(1/p).
 * @author Gregory Morse
 */
public class A344786 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A344786() {
    super(0, new A124175().getCR().divide(CR.E));
  }
}
