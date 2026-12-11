package irvine.oeis.a251;

import irvine.math.lattice.OrderedPairSumArrays;
import irvine.oeis.LambdaSequence;

/**
 * A251071 Number of (7+1)X(n+1) 0..2 arrays with no 2X2 subblock having x11-x00 less than x10-x01.
 * @author Gregory Morse
 */
public class A251071 extends LambdaSequence {

  /** Construct the sequence. */
  public A251071() {
    this(new OrderedPairSumArrays(3));
  }

  private A251071(final OrderedPairSumArrays counter) {
    super(1, n -> counter.count(8, Math.toIntExact(n + 1)));
  }
}
