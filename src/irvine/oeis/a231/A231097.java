package irvine.oeis.a231;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A231097 Decimal expansion of the power tower of the ratio e/Pi.
 * @author Gregory Morse
 */
public class A231097 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A231097() {
    super(0, LambertW.principal(CR.E.divide(CR.PI).log().negate()).negate().exp());
  }
}
