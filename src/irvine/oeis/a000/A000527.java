package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000527 Series-parallel numbers.
 * @author Sean A. Irvine
 */
public class A000527 extends IntegerGfSequence {

  // Riordan, p. 143, expansion in terms of A^(4).
  /** Construct the sequence. */
  public A000527() {
    super(4, SQ.shift(SQ.substitute(SeriesParser.parse("4*(13+14*x+3*x^2)*(1+x)/(1-x)^7"), SQ.shift(Series.create(new A000084()), 1)), 4));
  }
}
