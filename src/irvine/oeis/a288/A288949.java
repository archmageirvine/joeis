package irvine.oeis.a288;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.a001.A001358;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A288949 Numbers that are both the sum of two consecutive primes and the sum of two consecutive semiprimes.
 * @author Gregory Morse
 */
public class A288949 extends IntersectionSequence {

  /** Construct the sequence. */
  public A288949() {
    super(new A001043(), new FixedWindowSums(new A001358(), 2));
  }
}
