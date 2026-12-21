package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A402544 Decimal expansion of Sum_{k&gt;=1} O(k-1)/(k+1)^3, where O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A402544 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402544() {
    super(0, CR.valueOf(-53).multiply(Zeta.zeta(4)).divide(8)
      .add(CR.LOG2.multiply(7)
        .add(1).multiply(Zeta.zeta(3)))
      .add(CR.ONE
        .subtract(CR.LOG2.square()).multiply(2).multiply(Zeta.zeta(2)))
      .add(CR.LOG2.pow(4).divide(3))
      .subtract(CR.LOG2.multiply(8))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(8)));
  }
}
