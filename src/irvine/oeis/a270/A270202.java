package irvine.oeis.a270;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A270202 Permutation of natural numbers: a(1) = 1, a(2n) = A270189(1+a(n)), a(2n+1) = A270190(a(n)).
 * @author Gregory Morse
 */
public class A270202 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A270202() {
    super(1, new A005843().skip(1), terms(new A270189().skip(1)), terms(new A270190()), Recurse.BOTH);
  }
}
