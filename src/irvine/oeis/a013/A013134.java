package irvine.oeis.a013;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A013134 sin(tanh(x)+tan(x))=2*x-8/3!*x^3+64/5!*x^5-2816/7!*x^7+80896/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013134 extends EgfSequence {

  /** Construct the sequence. */
  public A013134() {
    super(0, 2, SQ.diff(SeriesParser.parse("sin((tanh(x)+tan(x)))")));
  }
}
