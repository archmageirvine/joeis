package irvine.oeis.a363;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A363290 Decimal expansion of the unique x &gt; 0 such that Sum_{n&gt;=0} 1/x^(n!) = 1.
 * @author Gregory Morse
 */
public class A363290 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A363290() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return new CR() {
          @Override
          protected Z approximate(final int precision) {
            // Since x >= 2, the tail starting at n! is at most 2^(1-n!).
            final CR t = x.inverse();
            CR sum = t;
            long factorial = 1;
            for (int k = 1; factorial <= 4L - precision; ++k) {
              sum = sum.add(t.pow(factorial));
              factorial *= k + 1;
            }
            return scale(sum.getApprox(precision - 2), -2);
          }
        };
      }
    }.inverseMonotone(CR.TWO, CR.THREE).execute(CR.ONE));
  }
}
