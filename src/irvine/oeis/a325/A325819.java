package irvine.oeis.a325;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325819 a(n) = A324213(A228058(n)).
 * @author Gregory Morse
 */
public class A325819 extends SimpleTransformSequence {

  private static Z coprimeCount(final Z n) {
    final Z sigma = Functions.SIGMA1.z(n);
    final Z d = n.multiply2().subtract(sigma).abs();
    if (d.isZero()) {
      return Z.TWO;
    }
    // Count the multiples in [n-sigma(n), n] by inclusion-exclusion.
    final Z left = sigma.subtract(n);
    Z total = Z.ZERO;
    for (final Z k : Jaguar.factor(d).divisors()) {
      final int mu = Functions.MOBIUS.i(k);
      if (mu != 0) {
        total = total.signedAdd(mu == 1, left.divide(k).add(n.divide(k)).add(1));
      }
    }
    return total;
  }

  /** Construct the sequence. */
  public A325819() {
    super(1, new A228058(), A325819::coprimeCount);
  }
}
