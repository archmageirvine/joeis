package irvine.oeis.a270;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A270666 E.g.f.: Product_{k&gt;=1} (1 + tan(x^k)).
 * @author Gregory Morse
 */
public class A270666 extends EgfSequence {

  /** Construct the sequence. */
  public A270666() {
    super(0, Series.createProduct("1+tan(x^k)", 1));
  }
}
