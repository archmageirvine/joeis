package irvine.oeis.a209;

import irvine.oeis.a005.A005153;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A209315 Number of ways to write 2n-1 = p+q with q practical, p and q-p both prime.
 * @author Gregory Morse
 */
public class A209315 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A209315() {
    super(1, new A005153(), n -> n, n -> 2 * n - 2);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPrime(2 * n - 1 - k) && isPrime(2 * k - 2 * n + 1);
  }
}
