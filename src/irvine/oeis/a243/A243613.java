package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243613 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243613 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243613() {
    super(Q::den, 1, 2, false, false, Comparator.reverseOrder());
  }
}
