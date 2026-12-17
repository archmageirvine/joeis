package irvine.oeis.a318;

import irvine.oeis.MatulaBranchSequence;

/**
 * A318186 Totally transitive numbers. Matula-Goebel numbers of totally transitive rooted trees.
 * @author Gregory Morse
 */
public class A318186 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A318186() {
    super(v -> transitive(v));
  }
}
