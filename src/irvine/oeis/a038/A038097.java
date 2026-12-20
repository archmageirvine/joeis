package irvine.oeis.a038;

import irvine.math.series.Series;
import irvine.oeis.a006.A006125;
import irvine.oeis.gf.EgfSequence;

/**
 * A038097 Number of rooted connected graphs on n labeled nodes where the root has degree 3.
 * @author Sean A. Irvine
 */
public class A038097 extends EgfSequence {

  /** Construct the sequence. */
  public A038097() {
    super(4, SQ.divide(SQ.integrate(SQ.integrate(SQ.integrate(SQ.integrate(Series.createEgf(new A038096()))))), Series.createEgf(new A006125())));
  }
}
