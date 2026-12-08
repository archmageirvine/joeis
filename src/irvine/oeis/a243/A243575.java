package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243575 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243575 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243575() {
    super(Q::num, 4, 12, Comparator.naturalOrder(), 1, 2, 3);
  }
}
