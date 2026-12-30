package irvine.oeis.a363;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A363229 Decimal expansion of e^(-2*LambertW(-log(2)/4)).
 * @author Gregory Morse
 */
public class A363229 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A363229() {
    super(1, LambertW.principal(CR.LOG2.divide(-4)).multiply(-2).exp());
  }
}
