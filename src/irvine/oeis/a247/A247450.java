package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A247450 Decimal expansion of c(4), a constant appearing in certain Euler double sums not expressible in terms of well-known constants.
 * @author Gregory Morse
 */
public class A247450 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A247450() {
    super(1, CR.LOG2.square().negate().multiply(Zeta.zeta(2)).divide(2)
      .add(CR.LOG2.pow(4).divide(12))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2))
      .add(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(4)));
  }
}
