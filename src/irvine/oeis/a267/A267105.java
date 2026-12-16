package irvine.oeis.a267;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a080.A080148;

/**
 * A267105 Permutation of natural numbers: a(1) = 1, a(A080147(n)) = 1+(2*a(n)), a(A080148(n)) = 2*a(n).
 * @author Gregory Morse
 */
public class A267105 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A267105() {
    super(1, new A080148(), EVEN, ODD, Recurse.BOTH);
  }
}
