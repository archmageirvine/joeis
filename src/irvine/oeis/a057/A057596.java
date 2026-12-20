package irvine.oeis.a057;

import irvine.math.series.Series;
import irvine.oeis.a000.A000045;
import irvine.oeis.gf.EgfSequence;

/**
 * A057596 E.g.f. is 1/E(x) where E(x) is e.g.f. for [1,0,1,1,2,3,5,8,...] with o.g.f. (1-x)/(1-x-x^2).
 * @author Sean A. Irvine
 */
public class A057596 extends EgfSequence {

  /** Construct the sequence. */
  public A057596() {
    super(0, SQ.divide(SQ.one(), SQ.add(SQ.one(), SQ.integrate(Series.createEgf(new A000045())))));
  }
}
