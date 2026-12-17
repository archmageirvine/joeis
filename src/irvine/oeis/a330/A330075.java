package irvine.oeis.a330;

import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfProductSequence;

/**
 * A330075 Expansion of e.g.f. Product_{k&gt;=1} (1 - log(1 - x^k) / k).
 * @author Gregory Morse
 */
public class A330075 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330075() {
    super(k -> SeriesParser.parse("1-log(1-x)/" + k));
  }
}
