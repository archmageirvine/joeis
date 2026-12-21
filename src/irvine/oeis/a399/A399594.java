package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399594 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * O(k-1)/(k+1)^3, where O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A399594 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399594() {
    super(0, CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(4)
      .subtract(Zeta.zeta(4).multiply(151).divide(32))
      .add(Zeta.zeta(3).multiply(7).multiply(CR.LOG2).divide(2))
      .subtract(Zeta.zeta(2).multiply(CR.LOG2.square()))
      .add(CR.LOG2.pow(4).divide(6))
      .subtract(Zeta.zeta(3).multiply(3).divide(4))
      .subtract(Zeta.zeta(2))
      .add(CR.PI.multiply(2))
      .subtract(CR.LOG2.multiply(4)));
  }
}
