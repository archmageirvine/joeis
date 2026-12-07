package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.oeis.gf.GfSequence;

/**
 * A090595 Fourth column (k=3) of triangle A084938.
 * @author Sean A. Irvine
 */
public class A090595 extends GfSequence {

  /** Construct the sequence. */
  public A090595() {
    super(0, SQ.pow(new AbstractInfiniteSeries<>() {
      @Override
      public Q coeff(final long n) {
        return Q.valueOf(Functions.FACTORIAL.z(n));
      }
    }, 3));
  }
}

