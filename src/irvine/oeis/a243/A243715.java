package irvine.oeis.a243;

import java.util.Comparator;

import irvine.math.q.Q;
import irvine.oeis.RationalTreeSequence;

/**
 * A243715 Irregular triangular array of numerators of all rational numbers ordered as in Comments.
 * @author Gregory Morse
 */
public class A243715 extends RationalTreeSequence {

  /** Construct the sequence. */
  public A243715() {
    super(Q::num, 1, -1, Comparator.naturalOrder(), 1);
  }
}
