package irvine.oeis.a208;

import irvine.oeis.a005.A005153;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A208246 Number of ways to write n = p+q with p prime or practical, and q-4, q, q+4 all practical.
 * @author Gregory Morse
 */
public class A208246 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A208246() {
    super(1, new A005153(), n -> 5, n -> n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPractical(k - 4) && isPractical(k + 4)
      && (isPrime(n - k) || isPractical(n - k));
  }
}
