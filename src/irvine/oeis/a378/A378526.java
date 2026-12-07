package irvine.oeis.a378;

import irvine.oeis.DirichletInverseSequence;

/**
 * A378526 Dirichlet inverse of A378548, where A378548 is the sum of divisors d of n such that n/d is odd with an even number of prime factors (counted with multiplicity).
 * even number of prime factors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A378526 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A378526() {
    super(new A378548());
  }
}
