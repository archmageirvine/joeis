package irvine.oeis.a331;

import irvine.oeis.SigmaFilterSequence;

/**
 * A331805 Integers k such that k is equal to the sum of the nonprime proper divisors of k.
 * @author Georg Fischer
 */
public class A331805 extends SigmaFilterSequence {

  /** Construct the sequence. */
  public A331805() {
    super(true);
  }

  @Override
  protected boolean accept(final long k, final long sigma, final long sopf) {
    return sigma - sopf == Math.multiplyExact(2, k);
  }
}
