package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243851 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243851 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243851() {
    super(Q::den, 1, 3, Comparator.reverseOrder(), 1);
  }
}
