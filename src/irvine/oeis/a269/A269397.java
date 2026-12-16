package irvine.oeis.a269;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a179.A179016;
import irvine.oeis.a213.A213713;
import irvine.oeis.a233.A233271;

/**
 * A269397 Permutation of natural numbers: a(1) = 1, a(A233271(1+n)) = A179016(1+a(n)), a(A269390(n)) = A213713(a(n)), where A179016, A233271 are the infinite trunks of binary beanstalk and inverted binary beanstalk and A213713, A269390 their complements.
 * @author Gregory Morse
 */
public class A269397 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A269397() {
    super(1, new A233271().skip(2), terms(new A179016().skip(2)), terms(new A213713()), Recurse.BOTH);
  }
}
