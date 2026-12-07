package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370323 Number of derangements of [n] having no adjacent 2-cycles, no adjacent 3-cycles and no adjacent 4-cycles.
 * @author Sean A. Irvine
 */
public class A370323 extends GfSequence {

  /** Construct the sequence. */
  public A370323() {
    super(0, Series.createSum("k! * x^k * ( (1-x)/(1-x^5) )^(k+1)", 0));
  }
}

