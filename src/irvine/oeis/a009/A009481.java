package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009481 Expansion of sin(sin(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009481 extends EgfSequence {

  /** Construct the sequence. */
  public A009481() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sin(x)*cos(x)))")));
  }
}
