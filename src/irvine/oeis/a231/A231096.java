package irvine.oeis.a231;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A231096 Decimal expansion of the power tower of the inverse of golden ratio.
 * @author Gregory Morse
 */
public class A231096 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A231096() {
    super(0, LambertW.principal(CR.PHI.inverse().log().negate()).negate().exp());
  }
}
