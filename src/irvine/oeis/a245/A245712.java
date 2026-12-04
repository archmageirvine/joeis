package irvine.oeis.a245;

import irvine.oeis.PermutationBisection;

/**
 * A245712 Permutation of natural numbers, odd bisection of A245706 incremented by one and halved: a(n) = (1+A245706((2*n)-1)) / 2.
 * (1+A245706((2*n)-1)) / 2.
 * @author Gregory Morse
 */
public class A245712 extends PermutationBisection {

  /** Construct the sequence. */
  public A245712() {
    super(new A245706(), true);
  }
}
