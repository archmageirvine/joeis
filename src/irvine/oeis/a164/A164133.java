package irvine.oeis.a164;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a118.A118134;
import irvine.oeis.a163.A163487;

/**
 * A164133 Primes p such that 4*p and 6*p are each the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A164133 extends IntersectionSequence {

  /** Construct the sequence. */
  public A164133() {
    super(new A118134(), new A163487());
  }
}
