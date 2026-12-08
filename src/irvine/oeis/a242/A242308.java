package irvine.oeis.a242;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A242308 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A242308 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A242308() {
    super(Q::num, 2, 1, true, false, Comparator.naturalOrder());
  }
}
