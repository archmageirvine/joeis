package irvine.oeis.a245;

import irvine.oeis.PermutationBisection;

/**
 * A245608 Permutation of natural numbers, the even bisection of A245606 halved: a(n) = A245606(2*n)/2.
 * @author Gregory Morse
 */
public class A245608 extends PermutationBisection {

  /** Construct the sequence. */
  public A245608() {
    super(new A245606(), false);
  }
}
