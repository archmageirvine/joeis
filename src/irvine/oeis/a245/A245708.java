package irvine.oeis.a245;

import irvine.oeis.PermutationBisection;

/**
 * A245708 Permutation of natural numbers, the odd bisection of A245606 incremented by one and halved: a(n) = (1+A245606((2*n)-1))/2.
 * (1+A245606((2*n)-1))/2.
 * @author Gregory Morse
 */
public class A245708 extends PermutationBisection {

  /** Construct the sequence. */
  public A245708() {
    super(new A245606(), true);
  }
}
