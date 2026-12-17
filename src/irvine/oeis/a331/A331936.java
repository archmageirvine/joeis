package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331936 Matula-Goebel numbers of semi-lone-child-avoiding rooted trees with at most one distinct non-leaf branch directly under any vertex (semi-achirality).
 * @author Gregory Morse
 */
public class A331936 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331936() {
    super(v -> semiReduced(v) && branches(v).filter(k -> k != 1).distinct().count() <= 1);
  }
}
