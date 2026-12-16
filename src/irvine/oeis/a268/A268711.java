package irvine.oeis.a268;

import irvine.oeis.RecursiveRankPermutation;

/**
 * A268711 Permutation of natural numbers: a(1) = 1, a(A268677(n)) = 2*a(n), a(A268678(n+1)) = 1+(2*a(n)).
 * @author Gregory Morse
 */
public class A268711 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A268711() {
    super(1, new A268677(), EVEN, ODD, Recurse.BOTH);
  }
}
