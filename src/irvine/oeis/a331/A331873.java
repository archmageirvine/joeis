package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331873 Matula-Goebel numbers of semi-lone-child-avoiding locally disjoint rooted trees.
 * @author Gregory Morse
 */
public class A331873 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331873() {
    super(v -> semiReduced(v) && disjoint(v));
  }
}
