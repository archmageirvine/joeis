package irvine.oeis.a059;

import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A059272 G.f. is g.f. for A059271 divided by g.f. for A059227.
 * @author Sean A. Irvine
 */
public class A059272 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A059272() {
    super(0, new A059271(), new A059227());
  }
}
