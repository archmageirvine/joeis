package irvine.oeis.a306;

import irvine.oeis.MatulaBranchSequence;

/**
 * A306203 Matula-Goebel numbers of balanced rooted semi-identity trees.
 * @author Gregory Morse
 */
public class A306203 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A306203() {
    super(t -> t.height() == t.root().escape(), v -> semiIdentity(v));
  }
}
