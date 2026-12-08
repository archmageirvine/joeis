package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243612 Irregular triangular array of numerators of all rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243612 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243612() {
    super(Q::num, 1, 2, false, true, Comparator.naturalOrder());
  }
}
