package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331967 Matula-Goebel numbers of lone-child-avoiding achiral rooted trees.
 * @author Gregory Morse
 */
public class A331967 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331967() {
    super(v -> v.outdegree() != 1 && branches(v).distinct().count() <= 1);
  }
}
