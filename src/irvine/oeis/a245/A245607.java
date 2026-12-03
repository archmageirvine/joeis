package irvine.oeis.a245;

import irvine.oeis.PermutationBisection;

/**
 * A245607 Permutation of natural numbers, the even bisection of A245605 halved: a(n) = A245605(2*n)/2.
 * @author Gregory Morse
 */
public class A245607 extends PermutationBisection {

  /** Construct the sequence. */
  public A245607() {
    super(new A245605(), false);
  }
}
