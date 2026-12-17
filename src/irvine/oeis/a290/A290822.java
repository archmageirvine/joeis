package irvine.oeis.a290;

import irvine.oeis.MatulaBranchSequence;

/**
 * A290822 Transitive numbers: Matula-Goebel numbers of transitive rooted trees.
 * @author Gregory Morse
 */
public class A290822 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A290822() {
    super(t -> transitive(t.root()), v -> true);
  }
}
