package irvine.oeis.a226;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A226121 Decimal expansion of sum_{n=1..infinity} n^3/(exp(2*Pi*n/13)-1).
 * @author Gregory Morse
 */
public class A226121 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A226121() {
    super(3, RapidRealSum.sum(0, false, k -> {
      CR sum = CR.ZERO;
      for (long j = 4L * k + 1; j <= 4L * (k + 1); ++j) {
        sum = sum.add(CR.valueOf(j).pow(3).divide(CR.TAU.multiply(j).divide(13).exp().subtract(1)));
      }
      return sum;
    }));
  }
}
