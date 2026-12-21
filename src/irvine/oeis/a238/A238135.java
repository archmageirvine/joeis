package irvine.oeis.a238;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A238135 Decimal expansion of Euler's Multi-Zeta Sum S(2,3) = Sum_{n &gt;= 1} (Sum_{k=1..n}((-1)^(k + 1)/k)^2/(n + 1)^3).
 * @author Gregory Morse
 */
public class A238135 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A238135() {
    super(0, CrFunctions.POLYLOG.cr(5, CR.HALF).multiply(4)
      .subtract(CR.ONE.divide(30).multiply(CR.LOG2.pow(5)))
      .subtract(CR.valueOf(17).divide(32).multiply(Zeta.zeta(5)))
      .subtract(CR.valueOf(11).divide(720).multiply(CR.PI.pow(4)).multiply(CR.LOG2))
      .add(CR.SEVEN.divide(4).multiply(Zeta.zeta(3)).multiply(CR.LOG2.square()))
      .add(CR.ONE.divide(18).multiply(CR.PI.square()).multiply(CR.LOG2.pow(3)))
      .subtract(CR.ONE.divide(8).multiply(CR.PI.square()).multiply(Zeta.zeta(3))));
  }
}
