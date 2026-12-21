package irvine.oeis.a393;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393118 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * (H(k)/k)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A393118 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393118() {
    super(0, CR.valueOf(41).divide(16).multiply(Zeta.zeta(4))
      .subtract(CR.SEVEN.divide(4).multiply(CR.LOG2).multiply(Zeta.zeta(3)))
      .add(CR.HALF.multiply(CR.LOG2.square()).multiply(Zeta.zeta(2)))
      .subtract(CR.ONE.divide(12).multiply(CR.LOG2.pow(4)))
      .subtract(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2)));
  }
}
