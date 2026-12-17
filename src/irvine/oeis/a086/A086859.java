package irvine.oeis.a086;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ProjectiveGroupOrders;

/**
 * A086859 a(n) = number of elements of order n in simple group L_2(8) of order 504.
 * @author Georg Fischer
 */
public class A086859 extends FiniteSequence {

  /** Construct the sequence. */
  public A086859() {
    super(1, FINITE, ProjectiveGroupOrders.psl2(8));
  }
}
