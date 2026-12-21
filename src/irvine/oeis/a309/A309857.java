package irvine.oeis.a309;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A309857 Primes p such that 2*p^3+1 is also prime.
 * @author Gregory Morse
 */
public class A309857 extends FilterSequence {

  /** Construct the sequence. */
  public A309857() {
    super(1, new A000040(), n -> n.pow(3).multiply(2).add(1).isProbablePrime());
  }
}
