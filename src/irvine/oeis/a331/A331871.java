package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331871 Matula-Goebel numbers of lone-child-avoiding locally disjoint rooted trees.
 * @author Gregory Morse
 */
public class A331871 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331871() {
    super(v -> v.outdegree() != 1 && disjoint(v));
  }
}
