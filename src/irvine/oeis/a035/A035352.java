package irvine.oeis.a035;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A035352 Number of increasing rooted polygonal cacti with bridges (mixed Husimi trees) with n nodes.
 * @author Sean A. Irvine
 */
public class A035352 extends EgfSequence {

  /** Construct the sequence. */
  public A035352() {
    super(1, SQ.reversion(SQ.integrate(SeriesParser.parse("exp(-(2*x-x^2)/(2*(1-x)))"))));
  }
}
