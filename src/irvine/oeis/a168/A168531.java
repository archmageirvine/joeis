package irvine.oeis.a168;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a007.A007304;
import irvine.oeis.recur.FixedWindowSums;

/**
 * A168531 Numbers that are the products of 3 distinct primes and they are sum of 3 consecutive products of 3 distinct primes.
 * @author Gregory Morse
 */
public class A168531 extends IntersectionSequence {

  /** Construct the sequence. */
  public A168531() {
    super(new FixedWindowSums(new A007304(), 3), new A007304());
  }
}
