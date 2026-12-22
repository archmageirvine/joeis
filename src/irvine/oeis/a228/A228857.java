package irvine.oeis.a228;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A228857 Odd primes p &gt; 3 for which 14*p+1 is also prime.
 * @author Gregory Morse
 */
public class A228857 extends FilterSequence {

  /** Construct the sequence. */
  public A228857() {
    super(1, new A000040().skip(2), n -> n.multiply(14).add(1).isProbablePrime());
  }
}
