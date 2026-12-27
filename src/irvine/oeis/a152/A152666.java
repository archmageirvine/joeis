package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A152666 Triangle read by rows: T(n,k) is the number of permutations of {1,2,...,n} having k runs of odd entries (0&lt;=k&lt;=ceiling(n/2)). For example, the permutation 321756498 has 3 runs of odd entries: 3, 175 and 9.
 * @author Gregory Morse
 */
public class A152666 extends BaseTriangle {

  private final boolean mOdd;

  protected A152666(final boolean odd) {
    super(odd ? 0 : 2, odd ? 0 : 2, odd ? 0 : 1, n -> (n + (odd ? 1 : 0)) / 2 + 1);
    mOdd = odd;
  }

  /** Construct the sequence. */
  public A152666() {
    this(true);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    final int r = (n + (mOdd ? 1 : 0)) / 2;
    return Binomial.binomial(n - r + 1, k).multiply(Binomial.binomial(r - 1, k - 1))
      .multiply(Functions.FACTORIAL.z(r)).multiply(Functions.FACTORIAL.z(n - r));
  }
}
