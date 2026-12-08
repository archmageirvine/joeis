package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243731 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243731 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243731() {
    super(Q::num, 1, 4, false, false, Comparator.reverseOrder());
  }
}
