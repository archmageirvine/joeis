package irvine.oeis.a316;

import irvine.oeis.MatulaBranchSequence;

/**
 * A316469 Matula-Goebel numbers of unlabeled rooted identity RPMG-trees, meaning the Matula-Goebel numbers of the branches of any non-leaf node are relatively prime.
 * @author Gregory Morse
 */
public class A316469 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A316469() {
    super(v -> identity(v) && coprime(v));
  }
}
