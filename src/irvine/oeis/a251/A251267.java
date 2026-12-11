package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251267 Number of (n+1)X(7+1) 0..1 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251267 extends LambdaSequence {

  /** Construct the sequence. */
  public A251267() {
    this(new OrderedPairSumArrays(2));
  }

  private A251267(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(Math.toIntExact(n + 1), 8));
  }
}
