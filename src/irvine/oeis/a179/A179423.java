package irvine.oeis.a179;

import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.oeis.gf.EgfSequence;

/**
 * A179423 E.g.f. A(x) = F(x)^2 where F(x) is the e.g.f. of A179421.
 * @author Gregory Morse
 */
public class A179423 extends EgfSequence {

  /** Construct the sequence. */
  public A179423() {
    super(0, SeriesRing.SQ.square(Series.createEgf(new A179421())));
  }
}
