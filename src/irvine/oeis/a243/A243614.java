package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243614 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243614 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243614() {
    super(Q::num, 1, 2, false, false, Comparator.reverseOrder());
  }
}
