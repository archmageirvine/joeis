package irvine.oeis.a117;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A117144 Partitions of n in which each part k occurs at least k times.
 * @author Sean A. Irvine
 */
public class A117144 extends GfSequence {

  /** Construct the sequence. */
  public A117144() {
    super(0, Series.createProduct("(1-x^k+x^(k^2))/(1-x^k)", 1));
  }
}
