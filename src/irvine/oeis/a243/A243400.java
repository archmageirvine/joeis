package irvine.oeis.a243;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A243400 Primes p such that p^6 - p^5 - p^4 - p^3 - p^2 - p - 1 is prime.
 * @author Gregory Morse
 */
public class A243400 extends FilterSequence {

  /** Construct the sequence. */
  public A243400() {
    super(1, new A000040(), p -> p.pow(6).multiply(p.subtract(2)).add(1).divide(p.subtract(1)).isProbablePrime());
  }
}
