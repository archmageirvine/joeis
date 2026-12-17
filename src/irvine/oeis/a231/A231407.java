package irvine.oeis.a231;

import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001422;

/**
 * A231407 Positive integers that are not the sum of distinct primes.
 * @author Georg Fischer
 */
public class A231407 extends A001422 {

  /** Construct the sequence. */
  public A231407() {
    super(new A000040());
  }
}
