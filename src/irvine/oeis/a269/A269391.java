package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a233.A233271;

/**
 * A269391 Permutation of natural numbers: a(1) = 1, a(A233271(1+n)) = 2*a(n), a(A269390(n)) = 1 + 2*a(n), where A233271 is the infinite trunk of inverted binary beanstalk and A269390 is its complement.
 * @author Gregory Morse
 */
public class A269391 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269391() {
    super(1, new A233271().skip(2), EVEN, ODD, Recurse.BOTH);
  }
}
