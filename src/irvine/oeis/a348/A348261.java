package irvine.oeis.a348;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A348261 Decimal expansion of the nontrivial number x for which x^Pi = Pi^x.
 * @author Gregory Morse
 */
public class A348261 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A348261() {
    super(1, LambertW.principal(CR.PI.log().negate().divide(CR.PI)).negate().exp());
  }
}
