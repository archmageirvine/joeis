package irvine.oeis.a035;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A035086 Number of increasing rooted polygonal cacti (Husimi graphs) with n nodes.
 * @author Sean A. Irvine
 */
public class A035086 extends EgfSequence {

  /** Construct the sequence. */
  public A035086() {
    super(1, SQ.reversion(SQ.integrate(SeriesParser.parse("exp(-(x^2)/(2*(1-x)))"))));
  }
}
