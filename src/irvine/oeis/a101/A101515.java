package irvine.oeis.a101;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A101515 Symmetric square array, read by antidiagonals, such that the inverse binomial transform of row n forms the sequence: {C(n,k)*A101514(k), 0&lt;=k&lt;=n}, where A101514 equals the main diagonal shift right.
 * the sequence: {C(n,k)*A101514(k), 0&lt;=k&lt;=n}, where A101514 equals the main diagonal shift right.
 * @author Gregory Morse
 */
public class A101515 extends LambdaArray {

  /** Construct the sequence. */
  public A101515() {
    this(MemorySequence.cachedSequence(new A101514()));
  }

  private A101515(final MemorySequence model) {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k),
        j -> Binomial.binomial(n, j).multiply(Binomial.binomial(k, j)).multiply(model.a(j))));
  }
}
