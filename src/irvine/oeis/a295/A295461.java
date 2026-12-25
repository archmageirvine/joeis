package irvine.oeis.a295;

import irvine.oeis.recur.UnorderedTreeDegreeSequence;

/**
 * A295461 Number of unlabeled rooted trees with 2n + 1 nodes in which all outdegrees are even.
 * @author Gregory Morse
 */
public class A295461 extends UnorderedTreeDegreeSequence {
  /** Construct the sequence. */
  public A295461() {
    super(0, Mode.EVEN);
  }
}
