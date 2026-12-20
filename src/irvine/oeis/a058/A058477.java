package irvine.oeis.a058;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A058477 Total number of multiple edges in all essentially series series-parallel networks with n labeled edges, multiple edges allowed.
 * @author Sean A. Irvine
 */
public class A058477 extends EgfSequence {

  /** Construct the sequence. */
  public A058477() {
    super(0, SQ.subtract(new A058476().s(), SeriesParser.parse("exp(-x)-1+x")));
  }
}
