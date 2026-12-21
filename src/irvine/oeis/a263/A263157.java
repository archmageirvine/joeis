package irvine.oeis.a263;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A263157 Decimal expansion of Pi*(5 - sqrt(2)/12).
 * @author Gregory Morse
 */
public class A263157 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A263157() {
    super(2, CR.PI.multiply(CR.FIVE.subtract(CR.SQRT2.divide(12))));
  }
}
