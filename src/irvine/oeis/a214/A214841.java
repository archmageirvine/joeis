package irvine.oeis.a214;

import irvine.oeis.a005.A005153;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A214841 Number of ways to write n=p+q/2, where p and q are practical numbers smaller than n.
 * @author Gregory Morse
 */
public class A214841 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A214841() {
    super(1, new A005153(), n -> 2, n -> n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return (k & 1) == 0 && isPractical(n - k / 2);
  }
}
