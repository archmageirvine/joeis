package irvine.oeis.a241;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A241837 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A241837 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A241837() {
    super(Q::den, 4, 12, Comparator.naturalOrder(), 1, 2, 3);
  }
}
