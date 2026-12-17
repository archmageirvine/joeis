package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331489 Matula-Goebel numbers of topologically series-reduced rooted trees.
 * @author Gregory Morse
 */
public class A331489 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331489() {
    super(v -> v.degree() != 2);
  }
}
