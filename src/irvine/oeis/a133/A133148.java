package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A133148 E.g.f.: Sum_{k&gt;=1} (x^k/k! / Product_{i=1..k} (1-x^i)).
 * @author Sean A. Irvine
 */
public class A133148 extends EgfSequence {

  /** Construct the sequence. */
  public A133148() {
    super(1, new AbstractInfiniteSeries<>() {
      private Series<Q> mS = SQ.zero();
      private long mK = 1;
      @Override
      public Q coeff(final long n) {
        while (n >= mK) {
          final Series<Q> prod = SQ.product(1, mK, SQ::oneMinusXToTheN);
          mS = SQ.add(mS, SQ.divide(SQ.shift(SQ.inverse(prod), mK), Q.valueOf(Functions.FACTORIAL.z(mK))));
          ++mK;
        }
        return mS.coeff(n);
      }
    });
  }
}
