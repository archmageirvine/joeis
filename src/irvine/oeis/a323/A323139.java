package irvine.oeis.a323;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;

/**
 * A323139 Integers that are not multiples of 6 and are the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A323139 extends FilterSequence {

  /** Construct the sequence. */
  public A323139() {
    super(1, new A001043(), t -> t.mod(6) != 0);
  }
}
