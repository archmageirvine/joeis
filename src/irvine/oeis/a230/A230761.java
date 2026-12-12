package irvine.oeis.a230;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A230761 Indices k where the sum over k-th powers of the integers in a k X k square in the Gaussian plane (A230308) is not == 0 (mod k).
 * @author Gregory Morse
 */
public class A230761 extends Sequence1 {

  private Z mN = Z.ZERO;

  // Corollary 3 of Fortuny Ayuso, Grau and Oller-Marcen, arXiv:1402.0333.
  static boolean vanishes(final Z n) {
    if (n.mod(24) == 0) {
      final FactorSequence fs = Jaguar.factor(n);
      for (final Z p : fs.toZArray()) {
        if (p.mod(4) == 3 && fs.getExponent(p) == 1 && n.mod(p.square().subtract(1)).isZero()) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    do {
      mN = mN.add(24);
    } while (vanishes(mN));
    return mN;
  }
}
