package irvine.oeis.a110;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A110829 Weight enumerator of [8,7,2] Reed-Muller code RM(2,3).
 * @author Georg Fischer
 */
public class A110829 extends FiniteSequence {

  protected A110829(final int length) {
    super(0, FINITE, new Z[0]);
    for (int k = 0; k <= length; k += 2) {
      add(Binomial.binomial(length, k));
    }
  }

  /** Construct the sequence. */
  public A110829() {
    this(8);
  }
}
