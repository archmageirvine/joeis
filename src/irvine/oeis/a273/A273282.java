package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A273282 Largest prime not exceeding the geometric mean of all prime divisors of n counted with multiplicity.
 * @author Gregory Morse
 */
public class A273282 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param upper choose the least prime at or above the mean
   */
  protected A273282(final boolean upper) {
    super(2, n -> {
      final int k = Functions.BIG_OMEGA.i(n);
      final Z r = Z.valueOf(n).root(k);
      if (upper) {
        return Functions.NEXT_PRIME.z(r.pow(k).equals(Z.valueOf(n)) ? r.subtract(1) : r);
      }
      return Functions.PREV_PRIME.z(r.add(1));
    });
  }

  /** Construct the sequence. */
  public A273282() {
    this(false);
  }
}
