package irvine.oeis.a320;

import irvine.oeis.MatulaBranchSequence;

/**
 * A320269 Matula-Goebel numbers of lone-child-avoiding rooted trees in which the non-leaf branches directly under any given node are all equal (semi-achirality).
 * @author Gregory Morse
 */
public class A320269 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A320269() {
    super(v -> v.outdegree() != 1 && branches(v).filter(k -> k != 1).distinct().count() <= 1);
  }
}
