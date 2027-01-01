package irvine.oeis.a270;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A270047 Decimal expansion of a constant related to the asymptotics of A137891.
 * @author Gregory Morse
 */
public class A270047 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A270047() {
    super(2, CrFunctions.BESSEL_I.cr(0, CR.FOUR).add(CrFunctions.BESSEL_I.cr(1, CR.FOUR)).multiply(2));
  }
}
