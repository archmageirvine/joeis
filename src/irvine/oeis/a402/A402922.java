package irvine.oeis.a402;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.IntersectionSequence;

/**
 * A402922 Numbers k such that A402920(k) = A402921(k) = k.
 * @author Sean A. Irvine
 */
public class A402922 extends IntersectionSequence {

  /** Construct the sequence. */
  public A402922() {
    super(0, new FixedPointPositionSequence(new A402920()), new FixedPointPositionSequence(new A402921()));
  }
}

