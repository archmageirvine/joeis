package irvine.oeis.a100;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.a051.A051163;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A100936 Symmetric square array, read by antidiagonals, where the inverse binomial transform of row n equals: [C(n,0)*1, C(n,1)*2,..., C(n,k)*A051163(k), ..., C(n,n)*A051163(n)] and where A051162 equals the antidiagonal sums.
 * [C(n,0)*1, C(n,1)*2,..., C(n,k)*A051163(k), ..., C(n,n)*A051163(n)] and where A051162 equals the antidiagonal
 * sums.
 * @author Gregory Morse
 */
public class A100936 extends LambdaArray {

  /** Construct the sequence. */
  public A100936() {
    this(MemorySequence.cachedSequence(new A051163()));
  }

  private A100936(final MemorySequence model) {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k),
        j -> Binomial.binomial(n, j).multiply(Binomial.binomial(k, j)).multiply(model.a(j))));
  }
}
