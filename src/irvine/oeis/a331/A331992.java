package irvine.oeis.a331;

import irvine.oeis.MatulaBranchSequence;

/**
 * A331992 Matula-Goebel numbers of semi-lone-child-avoiding achiral rooted trees.
 * @author Gregory Morse
 */
public class A331992 extends MatulaBranchSequence {

  /** Construct the sequence. */
  public A331992() {
    super(v -> semiReduced(v) && branches(v).distinct().count() <= 1);
  }
}
