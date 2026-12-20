package irvine.oeis.a058;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A058380 Essentially series series-parallel networks with n labeled edges, multiple edges not allowed.
 * @author Sean A. Irvine
 */
public class A058380 extends EgfSequence {

  /** Construct the sequence. */
  public A058380() {
    super(0, SQ.subtract(new A058379().s(), SeriesParser.parse("log(1+x)")));
  }
}
