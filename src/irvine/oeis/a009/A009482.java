package irvine.oeis.a009;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A009482 E.g.f. sin(sin(x)*cosh(x)) (odd powers only).
 * @author Sean A. Irvine
 */
public class A009482 extends EgfSequence {

  /** Construct the sequence. */
  public A009482() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((sin(x)*cosh(x)))")));
  }
}
