package irvine.oeis.a167;

import irvine.oeis.FilterSequence;
import irvine.oeis.a141.A141468;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A167915 Primes which are the sums of two consecutive nonprimes (A141468).
 * @author Gregory Morse
 */
public class A167915 extends FilterSequence {

  /** Construct the sequence. */
  public A167915() {
    super(1, new FixedWindowSums(new A141468(), 2), k -> k.isProbablePrime());
  }
}
