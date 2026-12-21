package irvine.oeis.a214;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A214508 Decimal expansion of the series limit Sum_{k&gt;=1} (-1)^(k+1) Sum_{t=1..k} 1/(t^2*(k+1)^2).
 * @author Gregory Morse
 */
public class A214508 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A214508() {
    super(0, CR.PI.pow(4).multiply(13).divide(288)
      .add(CR.ONE.divide(6).multiply(CR.PI.square()).multiply(CR.LOG2.square()))
      .subtract(CR.ONE.divide(6).multiply(CR.LOG2).multiply(CR.LOG2.pow(3)
          .add(Zeta.zeta(3).multiply(21))))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(4)));
  }
}
