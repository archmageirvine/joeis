package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a257.A257804;

/**
 * A260431 Permutation of natural numbers: a(1) = 1, a(A257804(n)) = 2*a(n), a(A257803(1+n)) = 1 + 2*a(n), where A257804 and A257803 give the positions of even and odd terms in A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A260431 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260431() {
    super(1, new A257804().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
