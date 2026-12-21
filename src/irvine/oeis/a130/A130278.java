package irvine.oeis.a130;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A130278 Number of degree-n permutations such that number of cycles of size 2k-1 is odd (or zero) for every k.
 * @author Sean A. Irvine
 */
public class A130278 extends EgfSequence {

  /** Construct the sequence. */
  public A130278() {
    super(0, SQ.multiply(SeriesParser.parse("1/sqrt(1-x^2)"), Series.createProduct("1+sinh(x^(2*k-1)/(2*k-1))", 1)));
  }
}
