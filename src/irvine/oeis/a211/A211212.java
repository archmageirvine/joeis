package irvine.oeis.a211;

import irvine.math.series.Series;
import irvine.oeis.gf.EgfSequence;
import irvine.oeis.recur.PeriodicSequence;

/**
 * A211212 4-alternating permutations of length 4n.
 * @author Georg Fischer
 */
public class A211212 extends EgfSequence {

  /** Construct the sequence. */
  public A211212() {
    super(0, 4, SQ.divide(SQ.one(), Series.createEgf(new PeriodicSequence(1, 0, 0, 0, -1, 0, 0, 0))));
  }
}
