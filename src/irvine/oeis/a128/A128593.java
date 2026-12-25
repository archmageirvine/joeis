package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000700;
import java.util.ArrayList;
import java.util.List;

/**
 * A128593 Column 1 of triangle A128592; a(n) = coefficient of q^(n+2) in the q-analog of the odd double factorials (2n+3)!! for n&gt;=0.
 * @author Gregory Morse
 */
public class A128593 extends Sequence0 {

  private final A000700 mDistinctOdd = new A000700();
  private final List<Z> mNumerator = new ArrayList<>();
  private int mN = 1;

  @Override
  public Z next() {
    ++mN;
    // At degrees <= mN, the finite product equals the infinite odd product.
    while (mNumerator.size() <= mN) {
      final Z p = mDistinctOdd.next();
      mNumerator.add((mNumerator.size() & 1) == 0 ? p : p.negate());
    }
    Z result = Z.ZERO;
    Z binomial = Z.ONE;
    for (int k = 0; k <= mN; ++k) {
      result = result.add(mNumerator.get(mN - k).multiply(binomial));
      binomial = binomial.multiply(mN + (long) k).divide(k + 1);
    }
    return result;
  }
}
