package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A269168 Rule 30 binary tree permutation: a(1) = 1, a(2n) = A269160(a(n)), a(2n+1) = A269164(1+a(n)).
 * @author Gregory Morse
 */
public class A269168 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269168() {
    super(1, new A005843().skip(1), new A269160()::a, terms(new A269164().skip(1)), Recurse.BOTH);
  }
}
