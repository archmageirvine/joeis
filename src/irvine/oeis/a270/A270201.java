package irvine.oeis.a270;

import irvine.oeis.RecursiveRankPermutation;

/**
 * A270201 Permutation of natural numbers: a(1) = 1, a(A270189(1+n)) = 2 * a(n), a(A270190(n)) = 1 + 2*a(n).
 * @author Gregory Morse
 */
public class A270201 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A270201() {
    super(1, new A270189().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
