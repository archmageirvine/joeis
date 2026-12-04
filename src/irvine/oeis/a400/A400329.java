package irvine.oeis.a400;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007602;

/**
 * A400329 Numbers that are both Zuckerman numbers (A007602) and happy numbers (A007770).
 * @author Sean A. Irvine
 */
public class A400329 extends FilterSequence {

  /** Construct the sequence. */
  public A400329() {
    super(1, new A007602(), k -> Predicates.HAPPY.is(k));
  }
}
