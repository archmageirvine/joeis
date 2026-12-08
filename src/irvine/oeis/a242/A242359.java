package irvine.oeis.a242;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A242359 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A242359 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A242359() {
    super(Q::den, 1, 2, true, false, Comparator.reverseOrder());
  }
}
