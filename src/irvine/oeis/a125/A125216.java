package irvine.oeis.a125;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A125216 Semiprimes s such that s-/+4 are primes.
 * @author Gregory Morse
 */
public class A125216 extends FilterSequence {

  /** Construct the sequence. */
  public A125216() {
    super(1, new A001358(), n -> n.subtract(4).isProbablePrime() && n.add(4).isProbablePrime());
  }
}
