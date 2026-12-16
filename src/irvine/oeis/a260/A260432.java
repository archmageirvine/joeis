package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a005.A005843;
import irvine.oeis.a257.A257803;
import irvine.oeis.a257.A257804;

/**
 * A260432 Permutation of natural numbers: a(1) = 1, a(2n) = A257804(a(n)), a(2n+1) = A257803(1+a(n)), where A257804 and A257803 give the positions of even and odd terms in A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A260432 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260432() {
    super(1, new A005843().skip(1), terms(new A257804().skip(1)), terms(new A257803().skip(1)), Recurse.BOTH);
  }
}
