package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251805 Number of (5+1)X(n+1) 0..3 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251805 extends LambdaSequence {

  /** Construct the sequence. */
  public A251805() {
    this(new OrderedPairSumArrays(4));
  }

  private A251805(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(6, Math.toIntExact(n + 1)));
  }
}
