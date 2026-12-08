package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243712 Irregular triangular array of denominators of all positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243712 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243712() {
    super(Q::den, 1, 3, false, false, Comparator.reverseOrder());
  }
}
