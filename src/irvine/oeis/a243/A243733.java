package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243733 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243733 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243733() {
    super(Q::num, 1, 5, false, false, Comparator.reverseOrder());
  }
}
