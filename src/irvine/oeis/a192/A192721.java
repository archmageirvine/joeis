package irvine.oeis.a192;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A192721 The number of pairs of permutations in the product group S_n X S_n with k common descents, n &gt;= 1 and 0 &lt;= k &lt;= n-1.
 * 0 &lt;= k &lt;= n-1.
 * @author Gregory Morse
 */
public class A192721 extends LambdaTriangle {

  /** Construct the sequence. */
  public A192721() {
    this(MemorySequence.cachedSequence(new A192722()));
  }

  private A192721(final MemorySequence model) {
    super(1, (n, k) -> Integers.SINGLETON.sum(k, n, j -> Binomial.binomial(j, k)
      .multiply(model.a(n * (n + 1L) / 2 + n - j)).multiply(((j - k) & 1) == 0 ? 1 : -1)));
  }
}
