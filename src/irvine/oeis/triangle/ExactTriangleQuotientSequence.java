package irvine.oeis.triangle;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.QuotientSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;

/**
 * An integer-valued sequence formed by dividing triangle entries by their one-based indices.
 * @author Gregory Morse
 */
public class ExactTriangleQuotientSequence extends QuotientSequence {

  /**
   * Construct the quotient.
   * @param numerator the zero-offset numerator sequence
   */
  protected ExactTriangleQuotientSequence(final Sequence numerator) {
    super(0, numerator, new A000027());
  }

  @Override
  public Z next() {
    final Q value = nextQ();
    if (!value.isInteger()) {
      throw new ArithmeticException("The selected entry is not divisible by its one-based index");
    }
    return value.num();
  }
}
