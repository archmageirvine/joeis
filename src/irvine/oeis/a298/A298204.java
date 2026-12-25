package irvine.oeis.a298;

import irvine.oeis.recur.UnorderedTreeDegreeSequence;

/**
 * A298204 Number of unlabeled rooted trees with n nodes in which all outdegrees are either 0, 1, or 3.
 * @author Gregory Morse
 */
public class A298204 extends UnorderedTreeDegreeSequence {
  /** Construct the sequence. */
  public A298204() {
    super(1, Mode.UNARY_TERNARY);
  }
}
