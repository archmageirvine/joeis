package irvine.oeis.a339;

import irvine.oeis.MatulaBranchSequence;

/**
 * A339193 Matula-Goebel numbers of unlabeled binary rooted semi-identity trees.
 * @author Gregory Morse
 */
public class A339193 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A339193() {
    super(v -> v.isLeaf() || (v.outdegree() == 2 && semiIdentity(v)));
  }
}
