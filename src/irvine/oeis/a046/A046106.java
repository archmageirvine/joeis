package irvine.oeis.a046;

import irvine.oeis.a001.A001411;
import irvine.oeis.a004.A004018;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A046106 G.f.: g.f. for A001411 / g.f. for A004018.
 * @author Sean A. Irvine
 */
public class A046106 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A046106() {
    super(0, new A001411(), new A004018());
  }
}
