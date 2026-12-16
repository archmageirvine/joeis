package irvine.oeis.a262;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a182.A182859;

/**
 * A262691 Permutation of natural numbers: a(1) = 1; a(A182859(n+1)) = 2*a(n), a(A080218(n)) = 1 + 2*a(n).
 * @author Gregory Morse
 */
public class A262691 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A262691() {
    super(1, new A182859().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
