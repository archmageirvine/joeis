package irvine.oeis.a231;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A231098 Decimal expansion of the power tower of the ratio Pi/e.
 * @author Gregory Morse
 */
public class A231098 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A231098() {
    super(1, LambertW.principal(CR.PI.divide(CR.E).log().negate()).negate().exp());
  }
}
