package irvine.oeis.a167;

import irvine.oeis.FilterSequence;
import irvine.oeis.a141.A141468;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A167610 Primes that are the sum of three consecutive nonprimes.
 * @author Gregory Morse
 */
public class A167610 extends FilterSequence {

  /** Construct the sequence. */
  public A167610() {
    super(1, new FixedWindowSums(new A141468(), 3), k -> k.isProbablePrime());
  }
}
