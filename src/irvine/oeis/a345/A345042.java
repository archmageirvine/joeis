package irvine.oeis.a345;

import irvine.oeis.FilterSequence;
import irvine.oeis.a034.A034962;

/**
 * A345042 The lesser of twin primes that are also the sum of 3 consecutive primes.
 * @author Gregory Morse
 */
public class A345042 extends FilterSequence {

  /** Construct the sequence. */
  public A345042() {
    super(1, new A034962(), t -> t.add(2).isProbablePrime());
  }
}
