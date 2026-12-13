package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370324 Number of derangements of [n] having no adjacent 2-cycles, no adjacent 3-cycles, no adjacent 4-cycles and  no adjacent 5-cycles.
 * @author Sean A. Irvine
 */
public class A370324 extends GfSequence {

  /** Construct the sequence. */
  public A370324() {
    super(0, Series.createSum("k! * x^k * ((1-x)/(1-x^6))^(k+1)", 0));
  }
}

