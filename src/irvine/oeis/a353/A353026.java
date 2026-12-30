package irvine.oeis.a353;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A353026 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not appeared that is a multiple of the smallest prime factor with minimal exponent of a(n-1) (cf. A067695).
 * @author Gregory Morse
 */
public class A353026 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A353026() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    final FactorSequence fs = Jaguar.factor(j);
    int min = Integer.MAX_VALUE;
    Z d = Z.ONE;
    for (final Z p : fs.toZArray()) {
      final int e = fs.getExponent(p);
      if (e < min) {
        min = e;
        d = p;
      } else if (e == min) {
        d = d.min(p);
      }
    }
    return multiple(d);
  }
}
