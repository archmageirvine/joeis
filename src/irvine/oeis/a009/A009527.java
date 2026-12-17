package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009527 Expansion of sin(tanh(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009527 extends EgfSequence {

  /** Construct the sequence. */
  public A009527() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tanh(x)*cos(x)))")));
  }
}
