package irvine.oeis.a227;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A227936 Triangular numbers which become primes when their rightmost digit is removed.
 * @author Gregory Morse
 */
public class A227936 extends FilterSequence {

  /** Construct the sequence. */
  public A227936() {
    super(1, new A000217(), n -> n.divide(10).isProbablePrime());
  }
}
