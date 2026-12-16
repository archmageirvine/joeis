package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a179.A179016;
import irvine.oeis.a213.A213713;

/**
 * A269402 Permutation of natural numbers: a(1) = 1, a(2n) = A179016(1+a(n)), a(2n+1) = A213713(a(n)).
 * @author Gregory Morse
 */
public class A269402 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269402() {
    super(1, new A005843().skip(1), terms(new A179016().skip(2)), terms(new A213713()), Recurse.BOTH);
  }
}
