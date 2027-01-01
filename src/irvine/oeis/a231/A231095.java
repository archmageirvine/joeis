package irvine.oeis.a231;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A231095 Decimal expansion of the power tower of Euler constant gamma.
 * @author Gregory Morse
 */
public class A231095 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A231095() {
    super(0, LambertW.principal(CR.GAMMA.log().negate()).negate().exp());
  }
}
