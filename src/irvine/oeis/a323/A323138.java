package irvine.oeis.a323;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.a008.A008588;

/**
 * A323138 Multiples of 6 that are not the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A323138 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A323138() {
    super(1, new A008588().skip(1), new A001043());
  }
}
