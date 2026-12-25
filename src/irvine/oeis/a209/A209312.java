package irvine.oeis.a209;

import irvine.oeis.a005.A005153;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A209312 Number of practical numbers p&lt;n with n-p and n+p both prime or both practical.
 * @author Gregory Morse
 */
public class A209312 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A209312() {
    super(1, new A005153(), n -> 1, n -> n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPrime(n - k) && isPrime(n + k)
      || isPractical(n - k) && isPractical(n + k);
  }
}
