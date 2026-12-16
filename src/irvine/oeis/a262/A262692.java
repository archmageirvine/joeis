package irvine.oeis.a262;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a080.A080218;
import irvine.oeis.a182.A182859;

/**
 * A262692 Permutation of natural numbers: a(1) = 1; thereafter a(2n) = A182859(1+a(n)), a(2n+1) = A080218(a(n)).
 * @author Gregory Morse
 */
public class A262692 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A262692() {
    super(1, new A005843().skip(1), terms(new A182859().skip(1)), terms(new A080218()), Recurse.BOTH);
  }
}
