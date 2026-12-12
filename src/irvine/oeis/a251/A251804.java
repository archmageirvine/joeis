package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251804 Number of (4+1)X(n+1) 0..3 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251804 extends LambdaSequence {

  /** Construct the sequence. */
  public A251804() {
    this(new OrderedPairSumArrays(4));
  }

  private A251804(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(5, Math.toIntExact(n + 1)));
  }
}
