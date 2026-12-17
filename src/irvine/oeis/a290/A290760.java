package irvine.oeis.a290;

import irvine.oeis.MatulaBranchSequence;

/**
 * A290760 Matula-Goebel numbers of transitive rooted identity trees (or transitive finitary sets).
 * @author Gregory Morse
 */
public class A290760 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A290760() {
    super(t -> transitive(t.root()), v -> identity(v));
  }
}
