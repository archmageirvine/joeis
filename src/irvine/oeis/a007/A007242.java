package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000521;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A007242 McKay-Thompson series of class 2a for the Monster group.
 * @author Sean A. Irvine
 */
public class A007242 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A007242() {
    super(0, SQ.sqrt(SQ.subtract(Series.create((Sequence) new A000521()), SQ.monomial(new Q(1728), 1))));
  }
}
