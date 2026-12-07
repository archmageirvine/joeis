package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a353.A353557;

/**
 * A378548 Sum of divisors d of n such that n/d is odd with an even number of prime factors (counted with multiplicity).
 * multiplicity).
 * @author Gregory Morse
 */
public class A378548 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378548() {
    super(new A000027(), 1, new A353557(), 1);
  }
}
