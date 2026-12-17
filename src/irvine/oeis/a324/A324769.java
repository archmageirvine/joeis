package irvine.oeis.a324;

import irvine.oeis.MatulaBranchSequence;

/**
 * A324769 Matula-Goebel numbers of fully anti-transitive rooted trees.
 * @author Gregory Morse
 */
public class A324769 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A324769() {
    super(t -> t.root().children().stream().allMatch(c -> avoids(t.root(), c)), v -> true);
  }
}
