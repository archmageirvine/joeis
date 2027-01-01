package irvine.oeis.a226;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A226120 Decimal expansion of Sum_{n&gt;=1} n^3/(exp(2*Pi*n/7)-1).
 * @author Gregory Morse
 */
public class A226120 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A226120() {
    super(2, RapidRealSum.sum(0, false, k -> {
      CR sum = CR.ZERO;
      for (long j = 2L * k + 1; j <= 2L * (k + 1); ++j) {
        sum = sum.add(CR.valueOf(j).pow(3).divide(CR.TAU.multiply(j).divide(7).exp().subtract(1)));
      }
      return sum;
    }));
  }
}
