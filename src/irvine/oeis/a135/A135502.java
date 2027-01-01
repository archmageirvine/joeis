package irvine.oeis.a135;

import irvine.oeis.FilterSequence;
import irvine.oeis.a111.A111592;

/**
 * A135502 Admirable numbers in the middle of twin primes.
 * @author Gregory Morse
 */
public class A135502 extends FilterSequence {

  /** Construct the sequence. */
  public A135502() {
    super(1, new A111592(), n -> n.subtract(1).isProbablePrime() && n.add(1).isProbablePrime());
  }
}
