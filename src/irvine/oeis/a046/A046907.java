package irvine.oeis.a046;

import irvine.math.series.Series;
import irvine.oeis.a000.A000112;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A046907 Number of isomorphism classes of irreducible posets with n labeled points.
 * @author Sean A. Irvine
 */
public class A046907 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A046907() {
    super(0, SQ.subtract(SQ.add(SQ.one(), SQ.one()), SQ.divide(SQ.one(), Series.create(new A000112()))));
  }
}
