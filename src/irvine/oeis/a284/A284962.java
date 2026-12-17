package irvine.oeis.a284;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ProjectiveGroupOrders;

/**
 * A284962 Number of elements of order n in the simple unitary group U3(7).
 * @author Sean A. Irvine
 */
public class A284962 extends FiniteSequence {

  /** Construct the sequence. */
  public A284962() {
    super(1, FINITE, ProjectiveGroupOrders.psu3(7));
  }
}

