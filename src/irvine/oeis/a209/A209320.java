package irvine.oeis.a209;

import irvine.oeis.a225.A225223;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A209320 Number of ways to write 2n = p+q with p and q both prime, p+1 and q-1 both practical.
 * @author Gregory Morse
 */
public class A209320 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A209320() {
    super(1, new A225223(), n -> 2, n -> 2 * n - 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPrime(2 * n - k) && isPractical(2 * n - k - 1);
  }
}
