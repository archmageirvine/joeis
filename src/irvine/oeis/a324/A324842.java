package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324842 Matula-Goebel numbers of rooted trees where the branches of any branch of any terminal subtree form a submultiset of the branches of the same subtree.
 * @author Gregory Morse
 */
public class A324842 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324842() {
    super(v -> branches(v).allMatch(k -> v.number() % k == 0));
  }
}
