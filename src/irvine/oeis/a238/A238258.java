package irvine.oeis.a238;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A238258 Decimal expansion of a constant related to A002465.
 * @author Gregory Morse
 */
public class A238258 extends DecimalExpansionSequence {

  private static final CR W = LambertW.principal(CR.TWO.negate().divide(CR.E.square()));

  /** Construct the sequence. */
  public A238258() {
    super(1, CR.TWO.negate().divide(W.multiply(W.add(CR.TWO))));
  }
}
