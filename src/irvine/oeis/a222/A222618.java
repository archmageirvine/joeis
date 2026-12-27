package irvine.oeis.a222;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;

/**
 * A222618 Multiples of 10 that are sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A222618 extends FilterSequence {

  /** Construct the sequence. */
  public A222618() {
    super(1, new A001043(), k -> k.mod(10) == 0);
  }
}
