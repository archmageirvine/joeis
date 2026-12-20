package irvine.oeis.a000;

import irvine.math.series.Series;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A000107 Number of rooted trees with n nodes and a single labeled node; pointed rooted trees; vertebrates.
 * @author Sean A. Irvine
 */
public class A000107 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A000107() {
    super(0, SQ.subtract(SQ.divide(SQ.one(), SQ.subtract(SQ.one(), Series.create(new A000081()))), SQ.one()));
  }
}
