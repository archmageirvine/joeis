package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013422 E.g.f.: arcsin(arcsin(x)-tanh(x)) (odd coefficients only).
 * @author Sean A. Irvine
 */
public class A013422 extends EgfSequence {

  /** Construct the sequence. */
  public A013422() {
    super(0, 2, SQ.diff(SeriesParser.parse("asin((asin(x)-tanh(x)))")));
  }
}
