package irvine.oeis.a245;

import irvine.oeis.PermutationBisection;

/**
 * A245711 Permutation of natural numbers, odd bisection of A245705 incremented by one and halved: a(n) = (1+A245705((2*n)-1)) / 2.
 * (1+A245705((2*n)-1)) / 2.
 * @author Gregory Morse
 */
public class A245711 extends PermutationBisection {

  /** Construct the sequence. */
  public A245711() {
    super(new A245705(), true);
  }
}
