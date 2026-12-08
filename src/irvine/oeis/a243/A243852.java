package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243852 Irregular triangular array of numerators of the positive rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243852 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243852() {
    super(Q::num, 1, 3, Comparator.reverseOrder(), 1);
  }
}
