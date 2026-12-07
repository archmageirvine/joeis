package irvine.oeis.a124;

import irvine.math.series.Series;
import irvine.oeis.gf.GfSequence;

/**
 * A124541 G.f.: A(x) = R_2(x)/R_1(x), where R_2(x) and R_1(x) are the g.f.s of row 2 (A124542) and row 1 (A124531), respectively, of table A124540.
 * respectively, of table A124540.
 * @author Gregory Morse
 */
public class A124541 extends GfSequence {

  /** Construct the sequence. */
  public A124541() {
    super(0, SQ.divide(Series.create(new A124542()), Series.create(new A124531())));
  }
}
