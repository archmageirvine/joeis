package irvine.oeis.a303;

import irvine.oeis.recur.UnorderedTreeDegreeSequence;

/**
 * A303023 Number of anti-binary (no binary branchings) unlabeled rooted trees with n nodes.
 * @author Gregory Morse
 */
public class A303023 extends UnorderedTreeDegreeSequence {
  /** Construct the sequence. */
  public A303023() {
    super(1, Mode.NO_BINARY);
  }
}
