package irvine.oeis.a168;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a006.A006881;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A168477 Numbers that are the product of two distinct primes and they are sum of two consecutive products of two distinct primes.
 * @author Gregory Morse
 */
public class A168477 extends IntersectionSequence {

  /** Construct the sequence. */
  public A168477() {
    super(new FixedWindowSums(new A006881(), 2), new A006881());
  }
}
