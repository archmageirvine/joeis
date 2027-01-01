package irvine.oeis.a377;

import irvine.oeis.FilterSequence;
import irvine.oeis.a287.A287961;

/**
 * A377848 Even numbers which are the sum of two palindromic primes.
 * @author Gregory Morse
 */
public class A377848 extends FilterSequence {

  /** Construct the sequence. */
  public A377848() {
    super(1, new A287961(), n -> n.isEven());
  }
}
