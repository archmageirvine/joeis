package irvine.oeis.a168;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a006.A006881;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A168530 Numbers that are the product of two distinct primes and they are sum of 3 consecutive products of two distinct primes.
 * @author Gregory Morse
 */
public class A168530 extends IntersectionSequence {

  /** Construct the sequence. */
  public A168530() {
    super(new FixedWindowSums(new A006881(), 3), new A006881());
  }
}
