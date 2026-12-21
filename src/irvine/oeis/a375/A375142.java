package irvine.oeis.a375;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A375142 Numbers whose powerful part (A057521) is a power of a squarefree number that is larger than 1 (A072777).
 * @author Gregory Morse
 */
public class A375142 extends FilterSequence {

  private static boolean accept(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int max = fs.maxExponent();
    if (max < 2) {
      return false;
    }
    for (final Z p : fs.toZArray()) {
      if (fs.getExponent(p) != 1 && fs.getExponent(p) != max) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A375142() {
    super(1, new A000027(), A375142::accept);
  }
}
