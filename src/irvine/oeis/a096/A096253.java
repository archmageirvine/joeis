package irvine.oeis.a096;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A096253 Decimal expansion of Sum_{n&gt;=1} 1/n^sqrt(n).
 * @author Gregory Morse
 */
public class A096253 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A096253() {
    super(1, RapidRealSum.sum(1, true, k -> {
      CR sum = CR.ZERO;
      for (long j = (long) k * k; j < (long) (k + 1) * (k + 1); ++j) {
        final CR x = CR.valueOf(j);
        sum = sum.add(x.pow(x.sqrt()).inverse());
      }
      return sum;
    }));
  }
}
