package irvine.oeis.a094;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A094090 Decimal expansion of positive solution to 5*(1-exp(u)) + u*exp(u) = 0.
 * @author Gregory Morse
 */
public class A094090 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A094090() {
    super(1, LambertW.principal(CR.FIVE.negate().exp().multiply(-5)).add(5));
  }
}
