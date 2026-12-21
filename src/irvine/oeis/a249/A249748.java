package irvine.oeis.a249;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A249748 Decimal expansion of a constant related to A177385.
 * @author Gregory Morse
 */
public class A249748 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A249748() {
    super(1, CR.PI.square().divide(12)
      .add(CR.LOG2.multiply(CR.ONE
          .add(CR.SQRT2).log()))
      .subtract(CR.ONE
        .add(CR.SQRT2).log().square().divide(2))
      .subtract(CrFunctions.POLYLOG.cr(2, CR.THREE
          .subtract(CR.SQRT2.multiply(2))).divide(2)).inverse());
  }
}
