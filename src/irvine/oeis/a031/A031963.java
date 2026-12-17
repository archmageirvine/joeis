package irvine.oeis.a031;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ProjectiveGroupOrders;

/**
 * A031963 a(n) = number of elements of order n in simple group L_2(7) of order 168.
 * @author Georg Fischer
 */
public class A031963 extends FiniteSequence {

  /** Construct the sequence. */
  public A031963() {
    super(1, FINITE, ProjectiveGroupOrders.psl2(7));
  }
}
