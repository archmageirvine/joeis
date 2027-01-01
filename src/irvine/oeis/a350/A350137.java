package irvine.oeis.a350;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A350137 Nonsquarefree numbers whose prime signature, except possibly the first and last parts, is all even.
 * @author Gregory Morse
 */
public class A350137 extends FilterNumberSequence {

  /**
   * Construct the sequence.
   * @param odd require an odd interior exponent
   */
  protected A350137(final boolean odd) {
    super(1, 2, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      if (fs.maxExponent() == 1) {
        return false;
      }
      final Z[] p = fs.toZArray();
      for (int k = 1; k < p.length - 1; ++k) {
        if ((fs.getExponent(p[k]) & 1) != 0) {
          return odd;
        }
      }
      return !odd;
    });
  }

  /** Construct the sequence. */
  public A350137() {
    this(false);
  }
}
