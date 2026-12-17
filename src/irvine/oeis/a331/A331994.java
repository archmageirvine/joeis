package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331994 Matula-Goebel numbers of semi-lone-child-avoiding rooted semi-identity trees.
 * @author Gregory Morse
 */
public class A331994 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331994() {
    super(v -> semiReduced(v) && semiIdentity(v));
  }
}
