package irvine.oeis.a306;

import irvine.oeis.MatulaBranchSequence;

/**
 * A306202 Matula-Goebel numbers of rooted semi-identity trees.
 * @author Gregory Morse
 */
public class A306202 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A306202() {
    super(v -> semiIdentity(v));
  }
}
