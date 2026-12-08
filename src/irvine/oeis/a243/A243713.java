package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243713 Irregular triangular array of numerators of all positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243713 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243713() {
    super(Q::num, 1, 3, false, false, Comparator.reverseOrder());
  }
}
