package irvine.oeis.a051;

import irvine.math.series.Series;
import irvine.oeis.a000.A000568;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A051337 Number of strongly connected tournaments on n nodes.
 * @author Sean A. Irvine
 */
public class A051337 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A051337() {
    super(0, SQ.subtract(SQ.add(SQ.one(), SQ.one()), SQ.divide(SQ.one(), Series.create(new A000568()))));
  }
}
