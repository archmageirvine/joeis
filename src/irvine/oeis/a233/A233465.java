package irvine.oeis.a233;

import irvine.math.function.Functions;
import irvine.oeis.SigmaFilterSequence;

/**
 * A233465 Numbers n such that sigma(n) = reversal(2n).
 * @author Georg Fischer
 */
public class A233465 extends SigmaFilterSequence {

  /** Construct the sequence. */
  public A233465() {
    super(false);
  }

  @Override
  protected boolean accept(final long k, final long sigma, final long sopf) {
    return sigma == Functions.REVERSE.l(Math.multiplyExact(2, k));
  }
}
