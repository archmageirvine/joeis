package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243854 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243854 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243854() {
    super(Q::den, 1, 4, Comparator.reverseOrder(), 1);
  }
}
