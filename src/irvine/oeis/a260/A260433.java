package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a257.A257803;

/**
 * A260433 Permutation of natural numbers: a(1) = 1, a(A257803(1+n)) = 2*a(n), a(A257804(n)) = 1 + 2*a(n), where A257803 and A257804 give the positions of odd and even terms in A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A260433 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260433() {
    super(1, new A257803().skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
