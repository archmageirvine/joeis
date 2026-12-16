package irvine.oeis.a268;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;

/**
 * A268712 Permutation of natural numbers: a(1) = 1, a(2n) = A268677(a(n)), a(2n+1) = A268678(1+a(n)).
 * @author Gregory Morse
 */
public class A268712 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A268712() {
    super(1, new A005843().skip(1), terms(new A268677()), terms(new A268678().skip(2)), Recurse.BOTH);
  }
}
