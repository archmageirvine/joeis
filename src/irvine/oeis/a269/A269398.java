package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a179.A179016;
import irvine.oeis.a233.A233271;

/**
 * A269398 Permutation of natural numbers: a(1) = 1, a(A179016(1+n)) = A233271(1+a(n)), a(A213713(n)) = A269390(a(n)), where A179016, A233271 are the infinite trunks of binary beanstalk and inverted binary beanstalk and A213713, A269390 are their complements.
 * @author Gregory Morse
 */
public class A269398 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269398() {
    super(1, new A179016().skip(2), terms(new A233271().skip(2)), terms(new A269390()), Recurse.BOTH);
  }
}
