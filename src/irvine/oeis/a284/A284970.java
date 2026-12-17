package irvine.oeis.a284;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ProjectiveGroupOrders;

/**
 * A284970 Number of elements of order n in the unitary group U3(8).
 * @author Sean A. Irvine
 */
public class A284970 extends FiniteSequence {

  /** Construct the sequence. */
  public A284970() {
    super(1, FINITE, ProjectiveGroupOrders.psu3(8));
  }
}

