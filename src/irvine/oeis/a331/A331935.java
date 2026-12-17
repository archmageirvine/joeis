package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331935 Matula-Goebel numbers of semi-lone-child-avoiding rooted trees.
 * @author Gregory Morse
 */
public class A331935 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331935() {
    super(v -> semiReduced(v));
  }
}
