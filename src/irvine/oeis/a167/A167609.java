package irvine.oeis.a167;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a141.A141468;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A167609 Primes which are not the sum of two consecutive nonprimes A141468.
 * @author Gregory Morse
 */
public class A167609 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A167609() {
    super(new A000040(), new FixedWindowSums(new A141468(), 2));
  }
}
