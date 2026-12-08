package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243848 Irregular triangular array of denominators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243848 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243848() {
    super(Q::den, 1, 2, Comparator.reverseOrder(), 1);
  }
}
