package irvine.oeis.a292;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A292902 Decimal expansion of Product_{j&gt;=1} (1 - exp(-j)).
 * @author Gregory Morse
 */
public class A292902 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A292902() {
    super(0, RapidRealSum.sum(1, true, k -> CR.ONE.subtract(CR.valueOf(-k).exp()).log()).exp());
  }
}
