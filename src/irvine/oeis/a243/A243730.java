package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243730 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243730 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243730() {
    super(Q::den, 1, 4, false, false, Comparator.reverseOrder());
  }
}
