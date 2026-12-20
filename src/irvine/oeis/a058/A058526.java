package irvine.oeis.a058;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.a052.A052241;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A058526 McKay-Thompson series of class 16e for the Monster group.
 * @author Sean A. Irvine
 */
public class A058526 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A058526() {
    super(0, SQ.sqrt(SQ.add(SQ.create(Q.ONE, Q.FOUR), SQ.shift(SQ.substitute(Series.create(new A052241().skip()), 4), 4))));
  }
}
