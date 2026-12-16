package irvine.oeis.a267;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a080.A080147;
import irvine.oeis.a080.A080148;

/**
 * A267107 "Chebyshev's bat permutation": a(1) = 1, a(A080147(n)) = A080148(a(n)), a(A080148(n)) = A080147(a(n)).
 * @author Gregory Morse
 */
public class A267107 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A267107() {
    super(1, new A080147(), terms(new A080148()), terms(new A080147()), Recurse.BOTH);
  }
}
