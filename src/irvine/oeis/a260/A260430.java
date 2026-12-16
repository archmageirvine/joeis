package irvine.oeis.a260;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a257.A257803;
import irvine.oeis.a257.A257804;

/**
 * A260430 Involution of natural numbers: a(1) = 1, a(A257803(1+n)) = A257804(a(n)), a(A257804(n)) = A257803(1+a(n)), where A257803 and A257804 give the positions of odd and even terms in A233271, the infinite trunk of inverted binary beanstalk.
 * @author Gregory Morse
 */
public class A260430 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A260430() {
    super(1, new A257803().skip(1), terms(new A257804().skip(1)), terms(new A257803().skip(1)), Recurse.BOTH);
  }
}
