package irvine.oeis.a325;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A325569 Numbers n for which A325565(n) &lt; A325568(n).
 * @author Gregory Morse
 */
public class A325569 extends FilterSequence {

  private static boolean accept(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final long upper = fs.bigOmega();
    if (upper <= 1) {
      return false;
    }
    final int count = A325565.count(n, fs);
    return count < upper && count < A325568.depth(n);
  }

  /** Construct the sequence. */
  public A325569() {
    super(1, new A000027(), A325569::accept);
  }
}
