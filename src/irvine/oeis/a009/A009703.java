package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009703 Expansion of tan(tan(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009703 extends EgfSequence {

  /** Construct the sequence. */
  public A009703() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tan(x)*cosh(x)))")));
  }
}
