package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399422 Decimal expansion of Sum_{k&gt;=1} O(k-1)/(2*k-1)^3, where O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A399422 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399422() {
    super(1, Zeta.zeta(4).multiply(83).divide(64)
      .add(Zeta.zeta(2).multiply(CR.LOG2.square()).divide(4))
      .subtract(CR.LOG2.pow(4).divide(24))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF)));
  }
}
