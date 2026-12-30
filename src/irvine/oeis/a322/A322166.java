package irvine.oeis.a322;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A322166 Decimal expansion of 2/W(2*e^5), where W is the Lambert W function.
 * @author Gregory Morse
 */
public class A322166 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A322166() {
    super(0, CR.TWO.divide(LambertW.principal(CR.FIVE.exp().multiply(2))));
  }
}
