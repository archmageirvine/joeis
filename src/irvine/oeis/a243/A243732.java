package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243732 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243732 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243732() {
    super(Q::den, 1, 5, false, false, Comparator.reverseOrder());
  }
}
