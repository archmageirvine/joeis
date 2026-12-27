package irvine.oeis.a335;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a014.A014612;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A335076 Numbers that are the sum of two consecutive semiprimes and also the sum of two consecutive 3-almost primes.
 * @author Gregory Morse
 */
public class A335076 extends IntersectionSequence {

  /** Construct the sequence. */
  public A335076() {
    super(new FixedWindowSums(new A001358(), 2), new FixedWindowSums(new A014612(), 2));
  }
}
