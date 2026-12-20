package irvine.oeis.a066;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001035;
import irvine.oeis.gf.EgfSequence;

/**
 * A066302 Reduced partially ordered sets (posets) with n labeled elements.
 * @author Sean A. Irvine
 */
public class A066302 extends EgfSequence {

  /** Construct the sequence. */
  public A066302() {
    super(0, SQ.substitute(Series.createEgf((Sequence) new A001035()), SQ.divide(SQ.x(), SQ.add(SQ.one(), SQ.x()))));
  }
}
