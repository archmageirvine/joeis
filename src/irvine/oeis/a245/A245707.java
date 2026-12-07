package irvine.oeis.a245;

import irvine.oeis.PermutationBisection;

/**
 * A245707 Permutation of natural numbers, the odd bisection of A245605 incremented by one and halved: a(n) = (1+A245605((2*n)-1))/2.
 * (1+A245605((2*n)-1))/2.
 * @author Gregory Morse
 */
public class A245707 extends PermutationBisection {

  /** Construct the sequence. */
  public A245707() {
    super(new A245605(), true);
  }
}
