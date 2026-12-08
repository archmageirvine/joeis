package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243714 Irregular triangular array of denominators of all rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243714 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243714() {
    super(Q::den, 1, -1, Comparator.naturalOrder(), 1);
  }
}
