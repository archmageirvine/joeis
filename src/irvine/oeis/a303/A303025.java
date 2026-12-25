package irvine.oeis.a303;

import irvine.oeis.recur.UnorderedTreeDegreeSequence;

/**
 * A303025 Number of series-reduced anti-binary (no unary or binary branchings) unlabeled rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A303025 extends UnorderedTreeDegreeSequence {
  /** Construct the sequence. */
  public A303025() {
    super(1, Mode.NO_UNARY_BINARY);
  }
}
