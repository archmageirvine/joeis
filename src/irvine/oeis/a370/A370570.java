package irvine.oeis.a370;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A370570 Number of permutations of [n] having no adjacent 2-cycles and no adjacent 3-cycles.
 * @author Sean A. Irvine
 */
public class A370570 extends GfSequence {

  /** Construct the sequence. */
  public A370570() {
    super(0, Series.createSum("k! * x^k / (1+x^2+x^3)^(k+1)", 0));
  }
}

