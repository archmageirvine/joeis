package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370383 Number of permutations of [n] having no substring [k,k+1,k+2,k+3,k+4].
 * @author Sean A. Irvine
 */
public class A370383 extends GfSequence {

  /** Construct the sequence. */
  public A370383() {
    super(0, Series.createSum("k! * ((x-x^5)/(1-x^5))^k", 0));
  }
}

