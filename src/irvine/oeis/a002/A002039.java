package irvine.oeis.a002;

import irvine.math.series.Series;
import irvine.oeis.Sequence;
import irvine.oeis.a143.A143348;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A002039 Convolution inverse of A143348.
 * @author Sean A. Irvine
 */
public class A002039 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A002039() {
    super(0, SQ.divide(SQ.one(), Series.create((Sequence) new A143348())));
  }
}
