package irvine.oeis.a322;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;

/**
 * A322613 Expansion of e.g.f. Product_{k&gt;=1} (1 - log(1 - x)*x^k).
 * @author Gregory Morse
 */
public class A322613 extends EgfSequence {

  /** Construct the sequence. */
  public A322613() {
    super(0, Series.createProduct("1-log(1-x)*x^k", 1));
  }
}
