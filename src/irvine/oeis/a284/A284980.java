package irvine.oeis.a284;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ProjectiveGroupOrders;

/**
 * A284980 Number of elements of order n in the simple unitary group U3(9).
 * @author Sean A. Irvine
 */
public class A284980 extends FiniteSequence {

  /** Construct the sequence. */
  public A284980() {
    super(1, FINITE, ProjectiveGroupOrders.psu3(9));
  }
}

