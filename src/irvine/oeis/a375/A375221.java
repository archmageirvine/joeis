package irvine.oeis.a375;

import irvine.math.cr.CR;
import irvine.oeis.a329.A329281;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A375221 Decimal expansion of 6^((3 + z_0.95)/6), where z_0.95 is the 95% quantile of the standard normal distribution (A329281).
 * @author Gregory Morse
 */
public class A375221 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A375221() {
    super(1, CR.SIX.pow(new A329281().getCR().add(3).divide(6)));
  }
}
