package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316503 Matula-Goebel numbers of unlabeled rooted identity trees with n nodes in which the branches of any node with more than one branch have empty intersection.
 * @author Gregory Morse
 */
public class A316503 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316503() {
    super(v -> identity(v) && (v.outdegree() <= 1 || coprime(v)));
  }
}
