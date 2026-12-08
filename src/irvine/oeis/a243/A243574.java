package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243574 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243574 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243574() {
    super(Q::den, 2, 1, true, false, Comparator.naturalOrder());
  }
}
