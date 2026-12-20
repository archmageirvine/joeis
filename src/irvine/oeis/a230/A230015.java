package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.oeis.SigmaFilterSequence;

/**
 * A230015 Numbers n such that reversal(n) = sigma(n)+2n.
 * @author Georg Fischer
 */
public class A230015 extends SigmaFilterSequence {

  /** Construct the sequence. */
  public A230015() {
    super(false);
  }

  @Override
  protected boolean accept(final long k, final long sigma, final long sopf) {
    return Functions.REVERSE.l(k) == Math.addExact(sigma, Math.multiplyExact(2, k));
  }
}
