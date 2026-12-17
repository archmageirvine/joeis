package irvine.oeis.a231;

import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001422;

/**
 * A231408 Positive integers that are not the sum of distinct odd primes.
 * @author Georg Fischer
 */
public class A231408 extends A001422 {

  /** Construct the sequence. */
  public A231408() {
    super(new A000040().skip());
  }
}
