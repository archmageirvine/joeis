package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399592 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k)/(k+1)^3, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A399592 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399592() {
    super(0, CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(5)
      .subtract(Zeta.zeta(4).multiply(181).divide(32))
      .add(Zeta.zeta(3).multiply(35).multiply(CR.LOG2).divide(8))
      .subtract(Zeta.zeta(2).multiply(5).multiply(CR.LOG2.square()).divide(4))
      .add(CR.LOG2.pow(4).multiply(5).divide(24))
      .subtract(Zeta.zeta(3).multiply(3).divide(4))
      .subtract(Zeta.zeta(2))
      .add(CR.PI.multiply(2))
      .subtract(CR.LOG2.multiply(4)));
  }
}
