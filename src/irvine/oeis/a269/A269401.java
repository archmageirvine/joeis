package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a179.A179016;

/**
 * A269401 Permutation of natural numbers: a(1) = 1, a(A179016(1+n)) = 2*a(n), a(A213713(n)) = 1 + 2*a(n), where A179016 is the infinite trunk of binary beanstalk and A213713 is its complement.
 * @author Gregory Morse
 */
public class A269401 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269401() {
    super(1, new A179016().skip(2), EVEN, ODD, Recurse.BOTH);
  }
}
