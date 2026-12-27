package irvine.oeis.a135;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A135752 E.g.f.: A(x) = 1 + Sum_{n&gt;=1} (1/n!)*Product_{k=1..n} [exp(kx) - 1].
 * @author Gregory Morse
 */
public class A135752 extends MemoryFunctionInt2Sequence<Z> {

  private int mN = -1;

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    return Integers.SINGLETON.sum(1, n - k + 1, j -> Binomial.binomial(n, j).multiply(Z.valueOf(k).pow(j - 1)).multiply(get(n - j, k - 1)));
  }

  @Override
  public Z next() {
    return Integers.SINGLETON.sum(0, ++mN, k -> get(mN, k));
  }
}
