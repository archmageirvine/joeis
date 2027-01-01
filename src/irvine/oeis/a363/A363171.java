package irvine.oeis.a363;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a064.A064549;

/**
 * A363171 Numbers k such that A064549(k) is an abundant number (A005101).
 * @author Gregory Morse
 */
public class A363171 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A363171() {
    super(1, 1, new A064549(), Predicates.ABUNDANT::is);
  }
}
