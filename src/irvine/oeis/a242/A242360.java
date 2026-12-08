package irvine.oeis.a242;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A242360 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A242360 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A242360() {
    super(Q::num, 1, 2, true, false, Comparator.reverseOrder());
  }
}
