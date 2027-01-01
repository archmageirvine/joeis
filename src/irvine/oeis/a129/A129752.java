package irvine.oeis.a129;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A129752 Triangular numbers t which are average of two consecutive primes p and p+4.
 * @author Gregory Morse
 */
public class A129752 extends FilterSequence {

  /** Construct the sequence. */
  public A129752() {
    super(1, new A000217(), n -> n.subtract(2).isProbablePrime() && !n.isProbablePrime() && n.add(2).isProbablePrime());
  }
}
