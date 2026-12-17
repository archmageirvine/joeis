package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013453 tan(tan(x)-tanh(x))=4/3!*x^3+544/7!*x^7+35840/9!*x^9+707584/11!*x^11...
 * @author Sean A. Irvine
 */
public class A013453 extends EgfSequence {

  /** Construct the sequence. */
  public A013453() {
    super(0, 2, SQ.diff(SeriesParser.parse("tan((tan(x)-tanh(x)))")));
  }
}
