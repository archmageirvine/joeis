package irvine.oeis.a329;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A329139 Numbers whose prime signature is an aperiodic word.
 * @author Gregory Morse
 */
public class A329139 extends FilterNumberSequence {

  private static boolean periodic(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] p = fs.toZArray();
    for (int d = 1; d <= p.length / 2; ++d) {
      if (p.length % d == 0) {
        int i = d;
        while (i < p.length && fs.getExponent(p[i]) == fs.getExponent(p[i - d])) {
          ++i;
        }
        if (i == p.length) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Construct the sequence.
   * @param periodic select periodic words
   */
  protected A329139(final boolean periodic) {
    super(1, 1, n -> periodic(n) == periodic);
  }

  /** Construct the sequence. */
  public A329139() {
    this(false);
  }
}
