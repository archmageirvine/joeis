package irvine.oeis.a105;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A105119 Numbers obtained by rotating right the indices in the prime signature of n.
 * @author Gregory Morse
 */
public class A105119 extends LambdaSequence {

  private static Z rotate(final long n, final boolean left) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] p = fs.toZArray();
    Z prod = Z.ONE;
    for (int k = 0; k < p.length; ++k) {
      final int j = left ? (k + 1) % p.length : (k + p.length - 1) % p.length;
      prod = prod.multiply(p[k].pow(fs.getExponent(p[j])));
    }
    return prod;
  }

  /** Construct the sequence. */
  public A105119() {
    this(false);
  }

  /**
   * Choose the direction of rotation.
   * @param left whether to rotate left instead of right
   */
  protected A105119(final boolean left) {
    super(1, n -> rotate(n, left));
  }
}
