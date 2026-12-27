package irvine.oeis.a185;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A185347 Semiprimes that are the sum of 10 consecutive primes.
 * @author Gregory Morse
 */
public class A185347 extends IntersectionSequence {

  /** Construct the sequence. */
  public A185347() {
    super(new FixedWindowSums(new A000040(), 10), new A001358());
  }
}
