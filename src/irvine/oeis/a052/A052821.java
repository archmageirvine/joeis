package irvine.oeis.a052;

import irvine.math.series.Series;
import irvine.oeis.a000.A000031;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A052821 A simple grammar: pairs of cycles of sequences.
 * @author Sean A. Irvine
 */
public class A052821 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A052821() {
    super(0, SQ.pow(SQ.subtract(Series.create(new A000031()), SQ.divide(SQ.one(), SQ.subtract(SQ.one(), SQ.x()))), 2));
  }
}
