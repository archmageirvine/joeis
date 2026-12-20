package irvine.oeis.a038;

import irvine.math.series.Series;
import irvine.oeis.a006.A006125;
import irvine.oeis.gf.EgfSequence;

/**
 * A038095 Number of rooted connected graphs on n labeled nodes where the root has degree 2.
 * @author Sean A. Irvine
 */
public class A038095 extends EgfSequence {

  /** Construct the sequence. */
  public A038095() {
    super(3, SQ.divide(SQ.integrate(SQ.integrate(SQ.integrate(Series.createEgf(new A038094())))), Series.createEgf(new A006125())));
  }
}
