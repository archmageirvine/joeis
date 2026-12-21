package irvine.oeis.a247;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A247319 Decimal expansion of Integral_{x=0..Pi} x*log(2*cos(x/2))^2 dx, the first of two definite integrals studied by Rutledge and Douglas, and using the constant A_4 (A214508).
 * @author Gregory Morse
 */
public class A247319 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A247319() {
    super(1, CR.PI.pow(4).multiply(79).divide(720)
      .add(CR.PI.square().multiply(CR.LOG2.square()).divide(6))
      .subtract(CR.LOG2.pow(4).divide(6))
      .subtract(CR.LOG2.multiply(7).multiply(Zeta.zeta(3)).divide(2))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(4)));
  }
}
