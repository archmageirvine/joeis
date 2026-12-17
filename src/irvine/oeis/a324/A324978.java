package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324978 Matula-Goebel numbers of rooted trees that are not identity trees but whose non-leaf terminal subtrees are all different.
 * @author Gregory Morse
 */
public class A324978 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324978() {
    super(t -> distinctNonleaves(t) && t.nodes().anyMatch(v -> !identity(v)), v -> true);
  }
}
