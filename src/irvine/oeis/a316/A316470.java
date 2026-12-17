package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316470 Matula-Goebel numbers of unlabeled rooted RPMG-trees, meaning the Matula-Goebel numbers of the branches of any non-leaf node are relatively prime.
 * @author Gregory Morse
 */
public class A316470 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316470() {
    super(v -> coprime(v));
  }
}
