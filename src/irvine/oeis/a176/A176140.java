package irvine.oeis.a176;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A176140 Semiprimes s such that both s + 3 and s - 3 are primes.
 * @author Gregory Morse
 */
public class A176140 extends FilterSequence {

  /** Construct the sequence. */
  public A176140() {
    super(1, new A001358(), n -> n.subtract(3).isProbablePrime() && n.add(3).isProbablePrime());
  }
}
