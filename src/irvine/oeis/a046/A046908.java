package irvine.oeis.a046;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001035;
import irvine.oeis.gf.EgfSequence;

/**
 * A046908 Number of irreducible posets with n labeled points.
 * @author Sean A. Irvine
 */
public class A046908 extends EgfSequence {

  /** Construct the sequence. */
  public A046908() {
    super(0, SQ.subtract(SQ.add(SQ.one(), SQ.one()), SQ.divide(SQ.one(), Series.createEgf((Sequence) new A001035()))));
  }
}
