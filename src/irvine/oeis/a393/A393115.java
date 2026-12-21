package irvine.oeis.a393;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393115 Decimal expansion of Sum_{k&gt;=1} (AH(k)/k)^2, where AH(k) = A058313(k)/A058312(k) is the k-th alternating harmonic (or skew-harmonic) number.
 * @author Gregory Morse
 */
public class A393115 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393115() {
    super(1, CR.LOG2.pow(4).divide(12)
      .add(CR.FIVE.divide(2).multiply(CR.LOG2.square()).multiply(Zeta.zeta(2)))
      .subtract(CR.valueOf(13).divide(8).multiply(Zeta.zeta(4)))
      .add(CrFunctions.POLYLOG.cr(4, CR.HALF).multiply(2)));
  }
}
