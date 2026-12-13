package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370384 Number of permutations of [n] having no substring [k,k+1,k+2,k+3,k+4,k+5].
 * @author Sean A. Irvine
 */
public class A370384 extends GfSequence {

  /** Construct the sequence. */
  public A370384() {
    super(0, Series.createSum("k! * ((x-x^6)/(1-x^6))^k", 0));
  }
}

