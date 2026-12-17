package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316502 Matula-Goebel numbers of unlabeled rooted trees with n nodes in which the branches of any node with more than one branch have empty intersection.
 * @author Gregory Morse
 */
public class A316502 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316502() {
    super(v -> v.outdegree() <= 1 || coprime(v));
  }
}
