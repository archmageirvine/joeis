package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324935 Matula-Goebel numbers of rooted trees whose non-leaf terminal subtrees are all different.
 * @author Gregory Morse
 */
public class A324935 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324935() {
    super(t -> distinctNonleaves(t), v -> true);
  }
}
