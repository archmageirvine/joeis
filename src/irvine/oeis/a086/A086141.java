package irvine.oeis.a086;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A086141 Permutation of A025487 (least prime signatures) which, when values are factored, exhibit self-similarity (cf. A008687).
 * @author Gregory Morse
 */
public class A086141 extends Sequence1 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // Each 1 starts a prime; each 0 increments every exponent so far.
    Z prod = Z.ONE;
    int k = 0;
    for (int j = mN.bitLength() - 1; j >= 0; --j) {
      if (mN.testBit(j)) {
        ++k;
      } else {
        prod = prod.multiply(Functions.PRIMORIAL_COUNT.z(k));
      }
    }
    return prod.multiply(Functions.PRIMORIAL_COUNT.z(k));
  }
}
