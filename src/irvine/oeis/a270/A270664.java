package irvine.oeis.a270;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A270664 E.g.f.: Product_{k&gt;=1} (1 + tanh(x^k)).
 * @author Gregory Morse
 */
public class A270664 extends EgfSequence {

  /** Construct the sequence. */
  public A270664() {
    super(0, Series.createProduct("1+tanh(x^k)", 1));
  }
}
