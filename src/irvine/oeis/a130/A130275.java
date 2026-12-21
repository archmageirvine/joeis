package irvine.oeis.a130;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.EgfSequence;

/**
 * A130275 Number of degree-n permutations such that number of cycles of size 2k is odd (or zero) for every k.
 * @author Sean A. Irvine
 */
public class A130275 extends EgfSequence {

  /** Construct the sequence. */
  public A130275() {
    super(0, SQ.multiply(SeriesParser.parse("sqrt((1+x)/(1-x))"), Series.createProduct("1+sinh(x^(2*k)/(2*k))", 1)));
  }
}
