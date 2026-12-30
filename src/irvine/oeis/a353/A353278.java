package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a020.A020639;
import irvine.oeis.transform.OrdinalTransformSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A353278 Ordinal transform of the function f(n) = [A020639(n), A341353(n)] for n &gt; 1, with f(1) = 1.
 * @author Gregory Morse
 */
public class A353278 extends OrdinalTransformSequence {

  // Set the bits of A156552 directly, avoiding the large recursion cache of A005941.
  private static Z valuation(final long n) {
    long m = n;
    Z v = Z.ZERO;
    int k = 0;
    while (m > 1) {
      final long p = Functions.LPF.l(m);
      v = v.setBit(Functions.PRIME_PI.i(p) - 1 + k++);
      m /= p;
    }
    return v.isZero() ? Z.ZERO : Functions.VALUATION.z(v, Z.THREE);
  }

  /** Construct the sequence. */
  public A353278() {
    super(1, new RestrictedGrowthTransformSequence(1, new A020639(), new LambdaSequence(1, A353278::valuation)));
  }
}
