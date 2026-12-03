package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts monic irreducible polynomials over a binary extension field with a given nonzero trace.
 * @author Gregory Morse
 */
public class NonzeroBinaryTraceSequence extends Sequence1 {

  private final Z mField;
  private int mN;

  /**
   * Construct the trace counts.
   * @param field field size, a power of 2
   */
  protected NonzeroBinaryTraceSequence(final int field) {
    mField = Z.valueOf(field);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (d.isOdd()) {
        // The trace on the subfield of index d is multiplied by d, hence must be zero for even d.
        sum = sum.add(mField.pow(mN / d.intValueExact() - 1L).multiply(Functions.MOBIUS.i(d)));
      }
    }
    return sum.divide(mN);
  }
}
