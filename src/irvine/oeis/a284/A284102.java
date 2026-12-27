package irvine.oeis.a284;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001358;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A284102 Numbers that are the sum of 10 consecutive primes and also the sum of 10 consecutive semiprimes.
 * @author Gregory Morse
 */
public class A284102 extends IntersectionSequence {

  /** Construct the sequence. */
  public A284102() {
    super(new FixedWindowSums(new A000040(), 10), new FixedWindowSums(new A001358(), 10));
  }
}
