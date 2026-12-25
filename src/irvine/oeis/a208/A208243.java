package irvine.oeis.a208;

import irvine.oeis.a287.A287681;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A208243 Number of ways to write 2n-1 = p+q, where p is a prime, and both q and q+2 are practical numbers (A005153).
 * @author Gregory Morse
 */
public class A208243 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A208243() {
    super(1, new A287681(), n -> 1, n -> 2 * n - 2);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPrime(2 * n - 1 - k);
  }
}
