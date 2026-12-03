package irvine.oeis.a331;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A331593 Numbers k that have the same number of distinct prime factors as A225546(k).
 * @author Gregory Morse
 */
public class A331593 extends FilterSequence {

  /** Construct the sequence. */
  public A331593() {
    super(1, new A000027(), A331593::accept);
  }

  private static boolean accept(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    int columns = 0;
    for (final Z p : fs.toZArray()) {
      columns |= fs.getExponent(p);
    }
    return Integer.bitCount(columns) == fs.omega();
  }
}
