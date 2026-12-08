package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243611 Irregular triangular array of denominators of all rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243611 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243611() {
    super(Q::den, 1, 2, false, true, Comparator.naturalOrder());
  }
}
