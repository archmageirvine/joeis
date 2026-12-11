package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251806 Number of (6+1)X(n+1) 0..3 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251806 extends LambdaSequence {

  /** Construct the sequence. */
  public A251806() {
    this(new OrderedPairSumArrays(4));
  }

  private A251806(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(7, Math.toIntExact(n + 1)));
  }
}
