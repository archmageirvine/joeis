package irvine.oeis.a344;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A344906 Decimal expansion of Sum_{k&gt;=0} arctan(1/2^k).
 * @author Gregory Morse
 */
public class A344906 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A344906() {
    super(1, CR.PI.divide(4).add(RapidRealSum.sum(0, true, k -> {
      final int n = 2 * k + 1;
      return CR.valueOf((k & 1) == 0 ? 1 : -1).divide(n).divide(CR.ONE.shiftLeft(n).subtract(1));
    })));
  }
}
