package irvine.oeis.a132;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A132647 Number of permutations of [n] having no substring [k,k+1,k+2,k+3].
 * @author Sean A. Irvine
 */
public class A132647 extends GfSequence {

  /** Construct the sequence. */
  public A132647() {
    super(0, Series.createSum("k!*((x^4-x)/(x^4-1))^k", 0));
  }
}

