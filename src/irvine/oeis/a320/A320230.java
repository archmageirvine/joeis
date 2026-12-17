package irvine.oeis.a320;

import irvine.oeis.MatulaBranchSequence;

/**
 * A320230 Matula-Goebel numbers of rooted trees in which the non-leaf branches directly under any given node are all equal.
 * @author Gregory Morse
 */
public class A320230 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A320230() {
    super(v -> branches(v).filter(k -> k != 1).distinct().count() <= 1);
  }
}
