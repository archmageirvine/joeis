package irvine.oeis.a209;

import irvine.oeis.a005.A005384;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A209253 Number of ways to write 2n-1 as the sum of a Sophie Germain prime and a practical number.
 * @author Gregory Morse
 */
public class A209253 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A209253() {
    super(1, new A005384(), n -> 2, n -> 2 * n - 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return isPractical(2 * n - 1 - k);
  }
}
