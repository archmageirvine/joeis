package irvine.oeis.a245;

import irvine.math.cr.CR;
import irvine.oeis.a255.A255273;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A245261 Decimal expansion of the maximum of Planck's radiation function.
 * @author Gregory Morse
 */
public class A245261 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A245261() {
    super(1, new A255273().getCR().multiply(15).divide(CR.PI.pow(4)));
  }
}
