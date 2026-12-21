package irvine.oeis.a393;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393119 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * (AH(k)/k)^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A393119 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393119() {
    super(1, CR.ONE.divide(6).multiply(CR.LOG2.pow(4))
      .add(CR.LOG2.square().multiply(2).multiply(Zeta.zeta(2)))
      .add(CR.SEVEN.divide(4).multiply(CR.LOG2).multiply(Zeta.zeta(3)))
      .subtract(CR.valueOf(61).divide(16).multiply(Zeta.zeta(4)))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(4)));
  }
}
