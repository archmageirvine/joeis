package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A402752 Decimal expansion of Sum_{k&gt;=0} 1/Fibonacci(2*k+1)!.
 * @author Sean A. Irvine
 */
public class A402752 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402752() {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        Z sum = Z.ZERO;
        long k = -1;
        while (true) {
          k += 2;
          final Z t = CR.valueOf(Functions.FACTORIAL.z(Functions.FIBONACCI.l(k))).inverse().getApprox(precision);
          if (t.isZero()) {
            return sum;
          }
          sum = sum.add(t);
        }
      }
    });
  }
}

