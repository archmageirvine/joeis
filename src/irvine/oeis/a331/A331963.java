package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331963 Matula-Goebel numbers of semi-lone-child-avoiding rooted identity trees.
 * @author Gregory Morse
 */
public class A331963 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331963() {
    super(v -> semiReduced(v) && identity(v));
  }
}
