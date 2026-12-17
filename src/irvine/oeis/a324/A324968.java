package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324968 Matula-Goebel numbers of rooted identity trees whose non-leaf terminal subtrees are all different.
 * @author Gregory Morse
 */
public class A324968 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324968() {
    super(t -> distinctNonleaves(t), v -> identity(v));
  }
}
