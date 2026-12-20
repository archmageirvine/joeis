package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a050.A050376;

/**
 * A052330 Let S_k denote the first 2^k terms of this sequence and let b_k be the smallest positive integer that is not in S_k; then the numbers b_k*S_k are the next 2^k terms.
 * @author Sean A. Irvine
 */
public class A052330 extends Sequence0 implements DirectSequence {

  private final DirectSequence mFactors = DirectSequence.create(new A050376());
  private long mN = -1;

  @Override
  public Z a(final Z n) {
    // The least missing product is the next Fermi-Dirac prime.
    Z product = Z.ONE;
    for (int k = 0; k < n.bitLength(); ++k) {
      if (n.testBit(k)) {
        product = product.multiply(mFactors.a(k + 1));
      }
    }
    return product;
  }

  @Override
  public Z a(final long n) {
    return a(Z.valueOf(n));
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
