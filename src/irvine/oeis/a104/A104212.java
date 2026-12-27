package irvine.oeis.a104;

import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007953;

/**
 * A104212 Sum of the digits of n when the sum is prime.
 * @author Gregory Morse
 */
public class A104212 extends FilterSequence {

  /** Construct the sequence. */
  public A104212() {
    super(1, new A007953(), s -> s.isPrime());
  }
}
