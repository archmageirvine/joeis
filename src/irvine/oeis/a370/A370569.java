package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370569 Number of permutations of [n] having no adjacent 2-cycles and no adjacent 4-cycles.
 * @author Sean A. Irvine
 */
public class A370569 extends GfSequence {

  /** Construct the sequence. */
  public A370569() {
    super(0, Series.createSum("k! * x^k * ( (1-x^2)/(1-x^6) )^(k+1)", 0));
  }
}

