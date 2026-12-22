package irvine.oeis.a179;

import irvine.math.Comparators;
import irvine.oeis.OrderedPartitionProfile;
import irvine.oeis.a000.A000081;

/**
 * A179438 Triangle T(n,k) read by rows: number of forests of rooted trees whose trees have sizes given by the k-th partition of n listed in Abramowitz and Stegun order, 1 &lt;= k &lt;= A000041(n).
 * @author Gregory Morse
 */
public class A179438 extends OrderedPartitionProfile {

  private static final A000081 TREES = new A000081();

  /** Construct the sequence. */
  public A179438() {
    super(0, Comparators.ABRAHAM_STEGUN, false, p -> A179314.multisets(p, TREES::a));
  }
}
