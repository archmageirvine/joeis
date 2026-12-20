package irvine.oeis.a046;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000798;
import irvine.oeis.gf.EgfSequence;

/**
 * A046912 Number of irreducible quasiorders with n labeled points.
 * @author Sean A. Irvine
 */
public class A046912 extends EgfSequence {

  /** Construct the sequence. */
  public A046912() {
    super(0, SQ.subtract(SQ.add(SQ.one(), SQ.one()), SQ.divide(SQ.one(), Series.createEgf((Sequence) new A000798()))));
  }
}
