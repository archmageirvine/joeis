package irvine.oeis.a158;

import irvine.oeis.FilterSequence;

/**
 * A158723 Greater of twin primes in A158720.
 * @author Gregory Morse
 */
public class A158723 extends FilterSequence {

  /** Construct the sequence. */
  public A158723() {
    super(1, new A158720(), p -> p.subtract(2).isProbablePrime());
  }
}
