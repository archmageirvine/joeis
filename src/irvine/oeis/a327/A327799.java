package irvine.oeis.a327;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A327799 Expansion of 1 / (1 + Sum_{i&gt;=1} Sum_{j=1..i} x^(i*j)).
 * @author Sean A. Irvine
 */
public class A327799 extends GfSequence {

  /** Construct the sequence. */
  public A327799() {
    super(0, SQ.inverse(SQ.add(SQ.one(), Series.createSum("x^(k^2) / (1 - x^k)", 1))));
  }
}
