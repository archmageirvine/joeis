package irvine.oeis.a403;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A403130 Decimal expansion of Sum_{k&gt;=0} 1/2^Fibonacci(2*k).
 * @author Sean A. Irvine
 */
public class A403130 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A403130() {
    super(1, new CR() {
      @Override
      protected Z approximate(final int precision) {
        final Z one = CR.ONE.getApprox(precision);
        Z sum = Z.ZERO;
        long k = -2;
        while (true) {
          k += 2;
          final Z t = one.shiftRight(Functions.FIBONACCI.l(k));
          if (t.isZero()) {
            return sum;
          }
          sum = sum.add(t);
        }
      }
    });
  }
}
