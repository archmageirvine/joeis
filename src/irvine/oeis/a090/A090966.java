package irvine.oeis.a090;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A090966 Decimal expansion of sum(k&gt;=0,sin(Pi*phi^k)) where phi=(1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A090966 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A090966() {
    super(0, RapidRealSum.sum(1, false, k -> CR.PI.multiply(CR.PHI.pow(-2L * k)).sin().multiply(k % 3 == 0 ? -1 : 1)
      .add(CR.PI.multiply(CR.PHI.pow(1L - 2L * k)).sin().multiply(k % 3 == 2 ? 1 : -1))));
  }
}
