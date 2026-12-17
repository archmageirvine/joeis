package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324845 Matula-Goebel numbers of rooted trees where the branches of no non-leaf branch of any terminal subtree form a submultiset of the branches of the same subtree.
 * @author Gregory Morse
 */
public class A324845 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324845() {
    super(v -> branches(v).noneMatch(k -> k > 1 && v.number() % k == 0));
  }
}
